package gn3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayScanBankCardNumberStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.scanner.ui.ConfirmScanBankCardResultUI;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.scanlib.ui.ScanView;
import dl.qs;
import fn3.k;
import fn3.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import je0.c;
import mq4.p;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wn3.h;
import wn3.i;
import wn3.j;
import wq4.ak;
import wq4.nc;
import wq4.oy4;
import wq4.x50;

/* loaded from: classes10.dex */
public class b extends j implements h, u0 {

    /* renamed from: g, reason: collision with root package name */
    public int f254727g;

    /* renamed from: h, reason: collision with root package name */
    public final String f254728h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f254729i;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f254730m;

    /* renamed from: n, reason: collision with root package name */
    public final WCPayScanBankCardNumberStruct f254731n;

    /* renamed from: o, reason: collision with root package name */
    public final Boolean f254732o;

    /* renamed from: p, reason: collision with root package name */
    public final String f254733p;

    /* renamed from: q, reason: collision with root package name */
    public final String f254734q;

    /* renamed from: r, reason: collision with root package name */
    public final fn3.j f254735r = new a(this);

    public b(int i16, ScanView scanView, i iVar, WCPayScanBankCardNumberStruct wCPayScanBankCardNumberStruct, Boolean bool, String str, String str2) {
        this.f254732o = Boolean.FALSE;
        this.f394014d = scanView;
        this.f394015e = iVar;
        this.f254731n = wCPayScanBankCardNumberStruct;
        this.f394016f = scanView.getContext();
        this.f254732o = bool;
        this.f254733p = str;
        this.f254734q = str2;
        if (bool.booleanValue()) {
            try {
                this.f254728h = z2.a("h5_" + new JSONObject(str2).getJSONObject("busi_base_info").getString("session_key"));
            } catch (JSONException e16) {
                m2.n("MicroMsg.BankCardHandler", e16, "", new Object[0]);
            }
        } else {
            this.f254728h = z2.a(w1.s() + System.currentTimeMillis());
        }
        j1.d().a(2693, this);
    }

    @Override // wn3.h
    public void a(int i16, Bundle bundle) {
        m2.j("MicroMsg.BankCardHandler", "notify Event: %d", Integer.valueOf(i16));
        if (i16 == 1 || i16 == 2) {
            this.f394014d.f();
        } else if (i16 == 3) {
            this.f394015e.x();
        } else {
            if (i16 != 5) {
                return;
            }
            this.f394014d.e();
        }
    }

    @Override // wn3.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void b(long j16, Bundle bundle) {
        if (bundle != null) {
            Bitmap bitmap = (Bitmap) bundle.getParcelable("param_card_bitmap");
            this.f254730m = bitmap;
            if (bitmap == null) {
                a(2, null);
                return;
            }
            if (this.f254732o.booleanValue()) {
                String str = this.f254728h;
                byte[] bArrA = x.a(this.f254730m);
                int i16 = this.f254727g;
                this.f254727g = i16 + 1;
                new k(3, 101, str, bArrA, i16, this.f254733p, this.f254734q, this.f254735r);
                return;
            }
            String str2 = this.f254728h;
            byte[] bArrA2 = x.a(this.f254730m);
            int i17 = this.f254727g;
            this.f254727g = i17 + 1;
            j1.d().g(new l(3, 101, str2, bArrA2, i17));
        }
    }

    @Override // wn3.d
    public void destroy() {
        j1.d().s(2693, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.BankCardHandler", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            a(2, null);
            return;
        }
        l lVar = (l) n1Var;
        if (this.f254728h.equals(lVar.f232229e)) {
            f fVar = lVar.f232228d.f66621b.f66604a;
            nc ncVar = fVar != null ? ((ak) fVar).f394837d : null;
            if (ncVar != null) {
                String str2 = ncVar.f405569e.f401720d;
                oy4 oy4Var = ncVar.f405569e.f401721e;
                x50 x50Var = oy4Var.f406891h;
                int i18 = (int) x50Var.f414019d;
                int i19 = (int) x50Var.f414020e;
                x50 x50Var2 = oy4Var.f406893m;
                Rect rect = new Rect(i18, i19, (int) x50Var2.f414019d, (int) x50Var2.f414020e);
                m2.j("MicroMsg.BankCardHandler", "cropRect %s", rect);
                Bitmap bitmap = this.f254730m;
                if (rect.left >= 0 && rect.top >= 0 && rect.width() > 0 && rect.width() <= bitmap.getWidth() && rect.height() > 0 && rect.height() <= bitmap.getHeight()) {
                    Bitmap bitmap2 = this.f254730m;
                    int i26 = rect.left;
                    int i27 = rect.top;
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(iHeight));
                    arrayList.add(Integer.valueOf(iWidth));
                    arrayList.add(Integer.valueOf(i27));
                    arrayList.add(Integer.valueOf(i26));
                    arrayList.add(bitmap2);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/scanner/card/result/BankCardHandler", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/scanner/card/result/BankCardHandler", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    if (bitmapCreateBitmap != null && !x8.K0(str2)) {
                        if (this.f254729i) {
                            Map map = ConfirmScanBankCardResultUI.f149940i;
                            if (!bitmapCreateBitmap.isRecycled() && !x8.K0(str2)) {
                                Intent intent = new Intent();
                                Context crossActivity = ((p) n0.c(p.class)).TenPaySDKABTestKindaEnable() ? ((p) n0.c(p.class)).getCrossActivity() : null;
                                if (crossActivity == null) {
                                    crossActivity = a3.f181960a;
                                    intent.addFlags(268435456);
                                }
                                intent.setClass(crossActivity, ConfirmScanBankCardResultUI.class);
                                intent.putExtra("_card_num_", str2);
                                String str3 = "_image_cache_key_" + str2;
                                ((HashMap) ConfirmScanBankCardResultUI.f149940i).put(str3, bitmapCreateBitmap);
                                intent.putExtra("_image_cache_key_", str3);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(intent);
                                Collections.reverse(arrayList2);
                                Context context = crossActivity;
                                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ConfirmScanBankCardResultUI", "startConfirm", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                crossActivity.startActivity((Intent) arrayList2.get(0));
                                ie0.a.f(context, "com/tencent/mm/plugin/scanner/ui/ConfirmScanBankCardResultUI", "startConfirm", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            }
                        } else {
                            ScanBankCardResultEvent scanBankCardResultEvent = new ScanBankCardResultEvent();
                            qs qsVar = scanBankCardResultEvent.f52073g;
                            qsVar.f213947a = str2;
                            qsVar.f213948b = bitmapCreateBitmap;
                            scanBankCardResultEvent.e();
                        }
                        this.f254731n.f59185d = 3L;
                        a(3, null);
                        return;
                    }
                }
            }
        }
        a(2, null);
    }
}
