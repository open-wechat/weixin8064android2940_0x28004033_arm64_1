package tm2;

import android.graphics.BitmapFactory;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseWxam;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import kotlin.jvm.internal.o;
import nt1.z;
import qt1.u;
import wq4.q04;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final FinderItem f365852d;

    /* renamed from: e, reason: collision with root package name */
    public final q04 f365853e;

    public a(FinderItem finderObj, q04 media) {
        o.g(finderObj, "finderObj");
        o.g(media, "media");
        this.f365852d = finderObj;
        this.f365853e = media;
    }

    public final int a(String str, String str2) throws IOException {
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                BitmapFactory.Options optionsJ0 = x.j0(str);
                FinderItem finderObj = this.f365852d;
                o.g(finderObj, "finderObj");
                int iC = finderObj.isNewLife() ? qy1.d.g().c(new RepairerConfigNewLifePostUseWxam()) : 0;
                if (iC != 0) {
                    if (iC == 1) {
                        return ((z) ((u) n0.c(u.class))).Ia(str, str2, optionsJ0.outWidth, optionsJ0.outHeight, 8, false);
                    }
                    if (iC == 2) {
                        return ((z) ((u) n0.c(u.class))).Ia(str, str2, optionsJ0.outWidth, optionsJ0.outHeight, 8, true);
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("[finderpost] WxamCompressTask run begin ");
        q04 q04Var = this.f365853e;
        sb6.append(q04Var.getString(9));
        m2.j("NewLife.LogPost.NewLifeMediaProcessStage", sb6.toString(), null);
        String string = q04Var.getString(0);
        String str = string + "_wxam";
        String string2 = q04Var.getString(1);
        String str2 = string2 + "_wxam";
        if (y1.g(q04Var.getString(0)) && y1.g(q04Var.getString(1))) {
            m2.e("NewLife.LogPost.NewLifeMediaProcessStage", "[finderpost]:WxamCompressTask wxam : already wxam! [" + q04Var.getString(0) + "]-[" + q04Var.getString(1) + ']', null);
        } else {
            int iA = a(string, str);
            int iA2 = a(string2, str2);
            m2.j("NewLife.LogPost.NewLifeMediaProcessStage", "[finderpost]:WxamCompressTask wxam : originPath:" + string + " originWxamPath:" + str + " thumbPath:" + string2 + " thumbWxamPath:" + str2 + " originWxamRet:" + iA + " targetWxamRet:" + iA2, null);
            if (iA == 0 && iA2 == 0) {
                w6.h(string);
                w6.h(string2);
                w6.c(str, string);
                w6.c(str2, string2);
                w6.h(str);
                w6.h(str2);
            }
        }
        m2.j("NewLife.LogPost.NewLifeMediaProcessStage", "[finderpost] WxamCompressTask run end " + q04Var.getString(9) + ": cost:[" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms]", null);
    }
}
