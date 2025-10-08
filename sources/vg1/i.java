package vg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gf5.c0;
import gf5.d0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class i {
    public static final void a(c0 c0Var, String mediaId, int i16, String mediaPath, d0 d0Var) {
        o.g(c0Var, "<this>");
        o.g(mediaId, "mediaId");
        o.g(mediaPath, "mediaPath");
        boolean z16 = true;
        if (!(mediaPath.length() == 0)) {
            String strI = w6.i(mediaPath, false);
            if (strI != null && strI.length() != 0) {
                z16 = false;
            }
            if (z16) {
                m2.e("MicroMsg.RoamBackupMsgItem", "getExternalPath fail, " + i16 + ", " + mediaPath + ", " + mediaId, null);
                mediaPath = "";
            } else {
                mediaPath = strI;
            }
            o.d(mediaPath);
        }
        c0Var.f238738e.add(mediaId);
        c0Var.f238739f.add(Integer.valueOf(i16));
        c0Var.f238740g.add(mediaPath);
        if (d0Var != null) {
            d0Var.f239132o.add(mediaId);
        }
        if (d0Var != null) {
            d0Var.f239133p.add(Integer.valueOf(i16));
        }
    }

    public static final void b(String tag, i8 msg, Object type, String mediaPath) {
        o.g(tag, "tag");
        o.g(msg, "msg");
        o.g(type, "type");
        o.g(mediaPath, "mediaPath");
        m2.j(tag, "talker=" + msg.V0() + ", createTime=" + msg.getCreateTime() + ", fromUser=" + msg.G0() + ", toUser=" + msg.Y0() + ", type=" + type + ", mediaPath=" + mediaPath, null);
    }
}
