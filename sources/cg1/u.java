package cg1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveQRCodeUI;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.net.NetError;

/* loaded from: classes14.dex */
public class u implements zf1.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupMoveQRCodeUI f23631d;

    public u(BackupMoveQRCodeUI backupMoveQRCodeUI) {
        this.f23631d = backupMoveQRCodeUI;
    }

    @Override // zf1.e
    public void D(int i16) {
        m2.j("MicroMsg.BackupMoveQRCodeUI", "onUpdateUIProgress backupState:%d", Integer.valueOf(i16));
        BackupMoveQRCodeUI backupMoveQRCodeUI = this.f23631d;
        if (backupMoveQRCodeUI.f87012i) {
            return;
        }
        if (i16 == -12) {
            tw4.e1.l(backupMoveQRCodeUI, R.string.a8l, 0, R.string.acg, 0, false, new r(this), null, R.color.f35537ej);
            return;
        }
        BackupMoveQRCodeUI backupMoveQRCodeUI2 = this.f23631d;
        if (i16 == -11 || i16 == -4) {
            backupMoveQRCodeUI.f87010g.setText(R.string.a8_);
            backupMoveQRCodeUI2.f87010g.setTextColor(backupMoveQRCodeUI2.getContext().getResources().getColor(R.color.a2y));
            backupMoveQRCodeUI2.f87009f.setImageResource(R.raw.backup_move_qrcode_light);
            backupMoveQRCodeUI2.f87011h.setVisibility(4);
            return;
        }
        if (i16 == 2) {
            m2.j("MicroMsg.BackupMoveQRCodeUI", "auth success. go to BackupMoveUI.", null);
            bg1.d.i().e().f444539a = 12;
            boolean z16 = x8.f182599a;
            MMWizardActivity.O6(backupMoveQRCodeUI2, new Intent(backupMoveQRCodeUI2, (Class<?>) BackupMoveUI.class));
            return;
        }
        if (i16 != 51) {
            switch (i16) {
                case -33:
                    backupMoveQRCodeUI.f87012i = true;
                    tw4.e1.l(backupMoveQRCodeUI, R.string.a8h, 0, R.string.f46641a70, R.string.f46643a72, false, new s(this), new t(this), R.color.f35537ej);
                    break;
                case NetError.ERR_BLOCKED_BY_ORB /* -32 */:
                    backupMoveQRCodeUI.f87012i = true;
                    tw4.e1.l(backupMoveQRCodeUI, R.string.a8i, 0, R.string.a6z, R.string.f46643a72, false, new p(this), new q(this), R.color.f35537ej);
                    break;
                case NetError.ERR_H2_OR_QUIC_REQUIRED /* -31 */:
                    backupMoveQRCodeUI.f87012i = true;
                    tw4.e1.l(backupMoveQRCodeUI, R.string.a8j, 0, R.string.f46641a70, R.string.f46643a72, false, new n(this), new o(this), R.color.f35537ej);
                    break;
            }
            return;
        }
        byte[] bArr = bg1.d.i().k().f15415q;
        ImageView imageView = backupMoveQRCodeUI2.f87009f;
        int length = bArr.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArr);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveQRCodeUI$2", "onUpdateUIProgress", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveQRCodeUI$2", "onUpdateUIProgress", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        imageView.setImageBitmap(bitmapDecodeByteArray);
        backupMoveQRCodeUI2.f87010g.setText(R.string.a97);
        backupMoveQRCodeUI2.f87010g.setTextColor(backupMoveQRCodeUI2.getContext().getResources().getColor(R.color.a0c));
        backupMoveQRCodeUI2.f87011h.setVisibility(4);
    }

    @Override // zf1.e
    public void H() {
    }
}
