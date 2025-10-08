package tv1;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.vfs.r6;
import hu0.x1;
import java.util.ArrayList;
import nt0.w1;
import xv.z;

/* loaded from: classes7.dex */
public abstract class g {
    public static boolean a(MMActivity mMActivity, int i16, int i17, Intent intent, String str) throws ClassNotFoundException {
        String strO;
        if (i16 == 1001 && i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
            if (stringArrayListExtra != null && stringArrayListExtra.size() >= 1) {
                String str2 = stringArrayListExtra.get(0);
                Intent intent2 = new Intent();
                intent2.setClassName(mMActivity, "com.tencent.mm.plugin.gallery.picker.view.ImageCropUI");
                intent2.putExtra("CropImageMode", 1);
                intent2.putExtra("CropImage_OutputPath", vj0.b.v() + "temp.cover");
                intent2.putExtra("CropImage_ImgPath", str2);
                mMActivity.startActivityForResult(intent2, 1002);
                return true;
            }
        } else if (i16 == 1002 && i17 == -1) {
            String str3 = vj0.b.v() + "temp.cover";
            String str4 = c.f367155a;
            if (x8.K0(str3)) {
                strO = "";
            } else {
                char[] cArr = z2.f182641a;
                String str5 = z2.b(str3.getBytes()) + "_t";
                r6 r6Var = new r6(c.f367155a);
                if (!r6Var.m() || !r6Var.w()) {
                    r6Var.H();
                }
                strO = new r6(r6Var, str5).o();
            }
            x.u(str3, 640, 640, Bitmap.CompressFormat.JPEG, 100, strO, true);
            System.currentTimeMillis();
            if (l3.da().f93440s == null) {
                l3.da().f93440s = new b();
            }
            b bVar = l3.da().f93440s;
            bVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strB = x1.b("uploadexdeivce", jCurrentTimeMillis, w1.h().h1(), "" + jCurrentTimeMillis);
            bVar.f367154d = strB;
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_ExdevicePictureUploader";
            lVar.f214949f = bVar;
            lVar.field_mediaId = strB;
            lVar.field_fullpath = strO;
            lVar.field_thumbpath = "";
            lVar.field_fileType = CdnLogic.kMediaTypeSmartHwPage;
            lVar.field_talker = "";
            lVar.field_priority = 1;
            lVar.field_needStorage = true;
            lVar.field_isStreamMedia = false;
            lVar.field_appType = 200;
            lVar.field_bzScene = 2;
            if (!((wv.l) ((z) n0.c(z.class))).fa(lVar)) {
                m2.e("MicroMsg.ExdevicePictureUploader", "hy: cdntra addSendTask failed. clientid:%s", strB);
            }
            return true;
        }
        return false;
    }

    public static void b(Context context, ImageView imageView, String str, int i16) {
        wu0.g gVarA;
        if (x8.K0(str) || "#".equals(str)) {
            imageView.setImageResource(i16);
            return;
        }
        if (l3.da().f93441t == null) {
            l3.da().f93441t = vu0.a.b();
        }
        vu0.a aVar = l3.da().f93441t;
        if (x8.K0(str)) {
            m2.s("MicroMsg.exdevice.SubCoreExDevice", "newImageOptions failed, url is null or nil, return default.", null);
            l3 l3VarDa = l3.da();
            if (l3VarDa.f93442u == null) {
                wu0.f fVar = new wu0.f();
                fVar.f417290k = 640;
                fVar.f417289j = 640;
                fVar.f417280a = false;
                fVar.f417281b = true;
                l3VarDa.f93442u = fVar.a();
            }
            gVarA = l3.da().f93442u;
        } else {
            wu0.f fVar2 = new wu0.f();
            fVar2.f417290k = 640;
            fVar2.f417289j = 640;
            fVar2.f417280a = false;
            fVar2.f417282c = true;
            fVar2.f417286g = py2.a.a();
            gVarA = fVar2.a();
        }
        aVar.h(str, imageView, gVarA);
    }

    public static void c(MMActivity mMActivity) {
        i1 i1Var = new i1((Context) mMActivity.getContext(), 1, false);
        i1Var.f198461i = new e(mMActivity);
        i1Var.f198469q = new f(mMActivity);
        i1Var.u();
    }
}
