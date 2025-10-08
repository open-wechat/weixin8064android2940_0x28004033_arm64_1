package com.tencent.kinda.framework.module.impl;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.lifecycle.y;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KScanWidget;
import com.tencent.kinda.gen.VoidStringStringBinaryCallback;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ScanBankCardConfirmResultEvent;
import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.b;
import com.tencent.mm.wallet_core.model.f1;
import com.tenpay.ndk.Encrypt;
import dl.ps;
import dl.qs;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import oq4.l;

/* loaded from: classes10.dex */
public class KindaScanWidgetImpl implements KScanWidget {
    private static final String TAG = "KindaScanWidgetImpl";
    private boolean isDismissOnScanFinish = true;
    private ScanWidgetLiteAppCallback liteAppCallback;
    private VoidStringStringBinaryCallback mCallback;
    private IListener mScanBankCardResultListener;
    private IListener scanBankCardConfirmResultListener;

    /* renamed from: com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl$1 */
    public class AnonymousClass1 extends IListener<ScanBankCardConfirmResultEvent> {
        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = 582289590;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(ScanBankCardConfirmResultEvent scanBankCardConfirmResultEvent) {
            ps psVar = scanBankCardConfirmResultEvent.f52072g;
            if (psVar.f213872b == 1 && !x8.K0(psVar.f213871a)) {
                ps psVar2 = scanBankCardConfirmResultEvent.f52072g;
                String str = psVar2.f213871a;
                Bitmap bitmap = psVar2.f213873c;
                String strReplaceAll = str.replaceAll("-", "").replaceAll(" ", "");
                if (KindaScanWidgetImpl.this.mCallback != null) {
                    KindaScanWidgetImpl.this.mCallback.call(KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll), strReplaceAll, KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                }
                if (KindaScanWidgetImpl.this.liteAppCallback != null) {
                    Intent intent = new Intent();
                    intent.putExtra("cardNumber", KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll));
                    intent.putExtra("scanResult", strReplaceAll);
                    intent.putExtra("imageData", KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                    KindaScanWidgetImpl.this.liteAppCallback.onScanCallback(intent);
                }
            }
            KindaScanWidgetImpl.this.scanBankCardConfirmResultListener.dead();
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl$2 */
    public class AnonymousClass2 extends IListener<ScanBankCardResultEvent> {
        public AnonymousClass2(y yVar) {
            super(yVar);
            this.__eventId = 96068484;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(ScanBankCardResultEvent scanBankCardResultEvent) {
            if (!x8.K0(scanBankCardResultEvent.f52073g.f213947a)) {
                qs qsVar = scanBankCardResultEvent.f52073g;
                String str = qsVar.f213947a;
                Bitmap bitmap = qsVar.f213948b;
                String strReplaceAll = str.replaceAll("-", "").replaceAll(" ", "");
                if (KindaScanWidgetImpl.this.mCallback != null) {
                    KindaScanWidgetImpl.this.mCallback.call(KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll), strReplaceAll, KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                }
                if (KindaScanWidgetImpl.this.liteAppCallback != null) {
                    Intent intent = new Intent();
                    intent.putExtra("cardNumber", KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll));
                    intent.putExtra("scanResult", strReplaceAll);
                    intent.putExtra("imageData", KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                    KindaScanWidgetImpl.this.liteAppCallback.onScanCallback(intent);
                }
            }
            KindaScanWidgetImpl.this.mScanBankCardResultListener.dead();
            return false;
        }
    }

    public interface ScanWidgetLiteAppCallback {
        void onScanCallback(Intent intent);
    }

    public KindaScanWidgetImpl() {
        b0 b0Var = b0.f50648d;
        this.scanBankCardConfirmResultListener = new IListener<ScanBankCardConfirmResultEvent>(b0Var) { // from class: com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl.1
            public AnonymousClass1(y b0Var2) {
                super(b0Var2);
                this.__eventId = 582289590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(ScanBankCardConfirmResultEvent scanBankCardConfirmResultEvent) {
                ps psVar = scanBankCardConfirmResultEvent.f52072g;
                if (psVar.f213872b == 1 && !x8.K0(psVar.f213871a)) {
                    ps psVar2 = scanBankCardConfirmResultEvent.f52072g;
                    String str = psVar2.f213871a;
                    Bitmap bitmap = psVar2.f213873c;
                    String strReplaceAll = str.replaceAll("-", "").replaceAll(" ", "");
                    if (KindaScanWidgetImpl.this.mCallback != null) {
                        KindaScanWidgetImpl.this.mCallback.call(KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll), strReplaceAll, KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                    }
                    if (KindaScanWidgetImpl.this.liteAppCallback != null) {
                        Intent intent = new Intent();
                        intent.putExtra("cardNumber", KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll));
                        intent.putExtra("scanResult", strReplaceAll);
                        intent.putExtra("imageData", KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                        KindaScanWidgetImpl.this.liteAppCallback.onScanCallback(intent);
                    }
                }
                KindaScanWidgetImpl.this.scanBankCardConfirmResultListener.dead();
                return false;
            }
        };
        this.mScanBankCardResultListener = new IListener<ScanBankCardResultEvent>(b0Var2) { // from class: com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl.2
            public AnonymousClass2(y b0Var2) {
                super(b0Var2);
                this.__eventId = 96068484;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(ScanBankCardResultEvent scanBankCardResultEvent) {
                if (!x8.K0(scanBankCardResultEvent.f52073g.f213947a)) {
                    qs qsVar = scanBankCardResultEvent.f52073g;
                    String str = qsVar.f213947a;
                    Bitmap bitmap = qsVar.f213948b;
                    String strReplaceAll = str.replaceAll("-", "").replaceAll(" ", "");
                    if (KindaScanWidgetImpl.this.mCallback != null) {
                        KindaScanWidgetImpl.this.mCallback.call(KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll), strReplaceAll, KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                    }
                    if (KindaScanWidgetImpl.this.liteAppCallback != null) {
                        Intent intent = new Intent();
                        intent.putExtra("cardNumber", KindaScanWidgetImpl.this.getEncryptDataWithHash(strReplaceAll));
                        intent.putExtra("scanResult", strReplaceAll);
                        intent.putExtra("imageData", KindaScanWidgetImpl.this.getBitmapByte(bitmap));
                        KindaScanWidgetImpl.this.liteAppCallback.onScanCallback(intent);
                    }
                }
                KindaScanWidgetImpl.this.mScanBankCardResultListener.dead();
                return false;
            }
        };
    }

    public String getEncryptDataWithHash(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Encrypt encrypt = new Encrypt();
        encrypt.setTimeStamp(f1.a());
        b.a().g();
        return encrypt.encryptPasswdWithRSA2048(str);
    }

    @Override // com.tencent.kinda.gen.KScanWidget
    public void dismissOnScanFinish(boolean z16) {
        this.isDismissOnScanFinish = !z16;
    }

    public byte[] getBitmapByte(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        try {
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.tencent.kinda.gen.KScanWidget
    public void scan(String str) {
        Context context = KindaContext.get();
        if (context == null) {
            m2.e(TAG, "KindaScanWidgetImpl scan() KindaContext.get() return null!", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 7);
        intent.putExtra("scan_bankcard_with_confirm_ui", this.isDismissOnScanFinish);
        intent.putExtra("bank_card_owner", str);
        intent.addFlags(536870912);
        l.j(context, "scanner", ".ui.ScanCardUI", intent, null);
        this.scanBankCardConfirmResultListener.alive();
        this.mScanBankCardResultListener.alive();
    }

    @Override // com.tencent.kinda.gen.KScanWidget
    public void setHandlerImpl(VoidStringStringBinaryCallback voidStringStringBinaryCallback) {
        this.mCallback = voidStringStringBinaryCallback;
    }

    public void setScanWidgetLiteAppCallback(ScanWidgetLiteAppCallback scanWidgetLiteAppCallback) {
        this.liteAppCallback = scanWidgetLiteAppCallback;
    }
}
