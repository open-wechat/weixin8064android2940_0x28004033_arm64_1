package i70;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import bv4.w;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import j70.o;
import oq4.l;

@cv4.b
/* loaded from: classes.dex */
public class e extends w implements o {
    public void aa(Activity activity, int i16, int i17, int i18, Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("max_select_count", i17);
        intent.putExtra("query_media_type", 2);
        intent.putExtra("query_source_type", i18);
        intent.addFlags(67108864);
        l.n(activity, "gallery", ".ui.GalleryEntryUI", intent, i16);
    }

    public boolean da(MMFragment mMFragment, String str, String str2, int i16) {
        boolean z16 = false;
        if (mMFragment == null) {
            m2.e("MicroMsg.TakePhotoUtil", "takePhotoFromSys fragment is null!", null);
        } else if (!gp.b.g(mMFragment.getContext()) && !gp.b.v(mMFragment.getContext()) && !gp.b.e(mMFragment.getContext())) {
            g7.f181202a = w6.i(str + str2, true);
            StringBuilder sb6 = new StringBuilder("takePhotoFromSys(), filePath = ");
            sb6.append(g7.f181202a);
            m2.j("MicroMsg.TakePhotoUtil", sb6.toString(), null);
            Activity context = mMFragment.getContext();
            String str3 = g7.f181202a;
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("system_config_prefs", 0).edit();
            editorEdit.putString("camera_file_path", str3);
            editorEdit.commit();
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            r6 r6Var = new r6(z7.a(str));
            if (!r6Var.m()) {
                try {
                    r6Var.H();
                } catch (Exception e16) {
                    m2.n("MicroMsg.TakePhotoUtil", e16, "", new Object[0]);
                }
            }
            if (r6Var.m()) {
                Uri uriB = i1.b(mMFragment.getContext(), new r6(g7.f181202a));
                intent.addFlags(2);
                intent.putExtra("output", uriB);
                try {
                    mMFragment.startActivityForResult(intent, i16);
                    z16 = true;
                } catch (ActivityNotFoundException e17) {
                    m2.e("MicroMsg.TakePhotoUtil", "takePhotoFromSys(), " + e17.getMessage(), null);
                }
            } else {
                m2.e("MicroMsg.TakePhotoUtil", "takePhotoFromSys(), dir not exist. ".concat(str), null);
            }
        }
        m2.j("MicroMsg.TakePhotoUtil", "takePhoto(), dir = [%s], filename = [%s], cmd = [%s], result = [%s]", str, str2, Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }
}
