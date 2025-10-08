package uz1;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.ytposedetect.YTPoseDetectInterface;
import rz1.u;
import vn.d1;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f377022d;

    public e(f fVar) {
        this.f377022d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d1 d1Var = this.f377022d.f377023d.f377042g;
        if (d1Var == null || d1Var.f384766c || !this.f377022d.f377023d.f377048p) {
            m2.e("MicroMsg.FaceReflectCam", "camera is null or has released!", null);
            return;
        }
        q qVar = this.f377022d.f377023d;
        if (qVar.G == 1) {
            return;
        }
        rz1.k kVar = rz1.j.f351087a;
        Context applicationContext = qVar.f377056x.getApplicationContext();
        q qVar2 = this.f377022d.f377023d;
        FaceActionUI faceActionUI = qVar2.f377056x;
        Camera camera = qVar2.f377042g.f384764a;
        int i16 = qVar2.B;
        TextView textView = qVar2.f377057y;
        rz1.i iVar = qVar2.H;
        int i17 = qVar2.f377045m;
        q qVar3 = this.f377022d.f377023d;
        Point point = new Point(qVar3.f377043h, qVar3.f377044i);
        q qVar4 = this.f377022d.f377023d;
        int i18 = qVar4.f377051s;
        String str = qVar4.f377052t;
        int i19 = qVar4.f377043h;
        int i26 = qVar4.f377044i;
        m2.j("MicroMsg.FaceActionLogic", "initFaceDetect\uff08\uff09", null);
        kVar.f351088a = applicationContext;
        kVar.f351089b = i16;
        kVar.f351092e = textView;
        kVar.f351093f = faceActionUI.getResources().getDisplayMetrics().widthPixels;
        kVar.f351094g = faceActionUI.getResources().getDisplayMetrics().heightPixels;
        m2.j("MicroMsg.FaceActionLogic", "mUiWidth:%s  mUiHeight\uff1a%s", Integer.valueOf(kVar.f351093f), Integer.valueOf(kVar.f351094g));
        kVar.f351090c = i18;
        kVar.f351091d = str;
        kVar.f351095h = i19;
        kVar.f351096i = i26;
        new Rect(0, 0, 0, 0);
        new Rect(0, 0, 0, 0);
        kVar.f351098k = true;
        m2.j("MicroMsg.FaceActionLogic", "action\uff1a%s,mActionHint:%s", Integer.valueOf(kVar.f351090c), kVar.f351091d);
        String str2 = kVar.f351091d;
        if (str2 != null) {
            kVar.f351092e.setText(str2);
        } else {
            int i27 = kVar.f351090c;
            if (i27 == 1) {
                kVar.f351092e.setText(R.string.c67);
            } else if (i27 == 2) {
                kVar.f351092e.setText(R.string.c68);
            }
        }
        YTPoseDetectInterface.start(applicationContext.getApplicationContext(), camera, i16, new rz1.h(kVar));
        m2.j("MicroMsg.FaceActionLogic", "init face detect, camera, rotate: %s", Integer.valueOf(i17));
        u uVar = u.B;
        uVar.f351125u = i17;
        int i28 = point.x;
        int i29 = point.y;
        uVar.f351126v = i28;
        uVar.f351127w = i29;
    }
}
