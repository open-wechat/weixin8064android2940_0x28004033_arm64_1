package cg1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class e1 implements zf1.e {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveUI f23583d;

    public e1(BackupMoveUI backupMoveUI) {
        this.f23583d = backupMoveUI;
    }

    @Override // zf1.e
    public void D(int i16) {
        zf1.g gVarE = bg1.d.i().e();
        m2.j("MicroMsg.BackupMoveUI", "onUpdateUIProgress state:%d, transferSession:%d, totalSession:%d", Integer.valueOf(i16), Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c));
        BackupMoveUI backupMoveUI = this.f23583d;
        if (i16 == -100) {
            int i17 = BackupMoveUI.f87025p;
            backupMoveUI.N6(1);
        }
        if (i16 == -23) {
            backupMoveUI.f87031n.setImageResource(R.raw.backup_move_error);
            backupMoveUI.f87028h.setText(R.string.a86);
            backupMoveUI.f87029i.setVisibility(4);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            BackupMoveUI.Q6(backupMoveUI);
            return;
        }
        if (i16 == -21) {
            backupMoveUI.f87031n.setImageResource(R.raw.backup_move_error);
            backupMoveUI.f87028h.setText(R.string.a8k);
            backupMoveUI.f87029i.setVisibility(4);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            BackupMoveUI.Q6(backupMoveUI);
            return;
        }
        if (i16 == -11) {
            backupMoveUI.f87031n.setImageResource(R.raw.backup_move_qrcode_dark);
            backupMoveUI.f87028h.setText(backupMoveUI.getString(R.string.a8t, Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c), "0M"));
            backupMoveUI.f87029i.setText(R.string.a8_);
            backupMoveUI.f87029i.setTextColor(backupMoveUI.getContext().getResources().getColor(R.color.a2y));
            backupMoveUI.f87029i.setVisibility(0);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            BackupMoveUI.Q6(backupMoveUI);
            return;
        }
        if (i16 == -4) {
            backupMoveUI.f87031n.setImageResource(R.raw.backup_move_qrcode_dark);
            bg1.d.i().k().f15416r.d(null, null);
            backupMoveUI.f87028h.setText(backupMoveUI.getString(R.string.a8t, Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c), "0M"));
            backupMoveUI.f87029i.setText(R.string.a8b);
            backupMoveUI.f87029i.setTextColor(backupMoveUI.getContext().getResources().getColor(R.color.a2y));
            backupMoveUI.f87029i.setVisibility(0);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            backupMoveUI.f87030m.setText(R.string.a7l);
            backupMoveUI.f87030m.setOnClickListener(new h1(backupMoveUI));
            bg1.d.i().k().f15404f = 1;
            return;
        }
        if (i16 == 1) {
            backupMoveUI.f87031n.setImageResource(R.drawable.bwk);
            backupMoveUI.f87028h.setText(R.string.a7v);
            backupMoveUI.f87029i.setText(R.string.a8r);
            backupMoveUI.f87029i.setVisibility(0);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            BackupMoveUI.Q6(backupMoveUI);
            return;
        }
        if (i16 == 51) {
            byte[] bArr = bg1.d.i().k().f15415q;
            ImageView imageView = backupMoveUI.f87031n;
            int length = bArr.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArr);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveUI$1", "onUpdateUIProgress", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveUI$1", "onUpdateUIProgress", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            imageView.setImageBitmap(bitmapDecodeByteArray);
            backupMoveUI.f87028h.setText(R.string.a97);
            backupMoveUI.f87028h.setTextColor(backupMoveUI.getContext().getResources().getColor(R.color.a0c));
            backupMoveUI.f87029i.setVisibility(4);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            BackupMoveUI.Q6(backupMoveUI);
            return;
        }
        if (i16 == 3) {
            backupMoveUI.finish();
            return;
        }
        if (i16 == 4) {
            backupMoveUI.f87031n.setImageResource(R.drawable.bwk);
            TextView textView = backupMoveUI.f87028h;
            Integer numValueOf = Integer.valueOf(gVarE.f444540b);
            Integer numValueOf2 = Integer.valueOf(gVarE.f444541c);
            bg1.d.i().k().getClass();
            textView.setText(backupMoveUI.getString(R.string.a9s, numValueOf, numValueOf2, hg1.i.T()));
            backupMoveUI.f87029i.setText(R.string.a9v);
            backupMoveUI.f87029i.setTextColor(backupMoveUI.getResources().getColor(R.color.el));
            backupMoveUI.f87029i.setVisibility(0);
            backupMoveUI.f87026f.setVisibility(4);
            backupMoveUI.f87027g.setVisibility(4);
            BackupMoveUI.Q6(backupMoveUI);
            return;
        }
        switch (i16) {
            case 12:
                backupMoveUI.f87031n.setImageResource(R.drawable.bwk);
                backupMoveUI.f87028h.setText(R.string.a94);
                backupMoveUI.f87029i.setText(R.string.a8r);
                backupMoveUI.f87029i.setTextColor(backupMoveUI.getResources().getColor(R.color.el));
                backupMoveUI.f87029i.setVisibility(0);
                backupMoveUI.f87026f.setVisibility(4);
                backupMoveUI.f87027g.setVisibility(4);
                BackupMoveUI.Q6(backupMoveUI);
                break;
            case 13:
                backupMoveUI.f87031n.setImageResource(R.drawable.bwk);
                backupMoveUI.f87028h.setText(backupMoveUI.getString(R.string.a7r, Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c)));
                backupMoveUI.f87029i.setText(R.string.a8r);
                backupMoveUI.f87029i.setTextColor(backupMoveUI.getResources().getColor(R.color.el));
                backupMoveUI.f87029i.setVisibility(0);
                backupMoveUI.f87026f.setVisibility(4);
                backupMoveUI.f87027g.setVisibility(4);
                BackupMoveUI.Q6(backupMoveUI);
                break;
            case 14:
                backupMoveUI.f87031n.setImageResource(R.drawable.bwk);
                TextView textView2 = backupMoveUI.f87028h;
                Integer numValueOf3 = Integer.valueOf(gVarE.f444540b);
                Integer numValueOf4 = Integer.valueOf(gVarE.f444541c);
                bg1.d.i().k().getClass();
                textView2.setText(backupMoveUI.getString(R.string.a9s, numValueOf3, numValueOf4, hg1.i.T()));
                backupMoveUI.f87029i.setText(R.string.a8r);
                backupMoveUI.f87029i.setTextColor(backupMoveUI.getResources().getColor(R.color.el));
                backupMoveUI.f87029i.setVisibility(0);
                backupMoveUI.f87026f.setVisibility(4);
                backupMoveUI.f87027g.setVisibility(4);
                BackupMoveUI.Q6(backupMoveUI);
                break;
            case 15:
                backupMoveUI.f87031n.setImageResource(R.drawable.bwl);
                backupMoveUI.f87028h.setText(R.string.a8m);
                backupMoveUI.f87029i.setText(backupMoveUI.getString(R.string.a8n, Integer.valueOf(gVarE.f444540b), Integer.valueOf(gVarE.f444541c)));
                backupMoveUI.f87029i.setTextColor(backupMoveUI.getResources().getColor(R.color.el));
                backupMoveUI.f87026f.setText(R.string.a7i);
                backupMoveUI.f87029i.setVisibility(0);
                backupMoveUI.f87026f.setVisibility(0);
                backupMoveUI.f87027g.setVisibility(4);
                backupMoveUI.f87026f.setOnClickListener(new d1(this));
                BackupMoveUI.Q6(backupMoveUI);
                break;
        }
    }

    @Override // zf1.e
    public void H() {
    }
}
