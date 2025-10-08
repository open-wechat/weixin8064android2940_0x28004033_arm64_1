package j42;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.w1;
import rg0.j1;
import sf2.j5;
import wq4.q04;
import xm2.ha;

/* loaded from: classes2.dex */
public abstract class w {
    public static final boolean a(BaseFinderFeed baseFinderFeed) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia first;
        LinkedList<FinderMedia> media2;
        kotlin.jvm.internal.o.g(baseFinderFeed, "<this>");
        a20 a20Var = a20.f118939a;
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_ring_tone_entrance_switch, true)) {
            return false;
        }
        FinderObject finderObject = baseFinderFeed.getFeedObject().getFinderObject();
        if (i0.i(finderObject) != 4 || baseFinderFeed.getFeedObject().isMemberFeed()) {
            return false;
        }
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        if ((objectDesc2 != null ? objectDesc2.getMedia() : null) != null) {
            FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
            if (!((objectDesc3 == null || (media2 = objectDesc3.getMedia()) == null || !media2.isEmpty()) ? false : true) && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (first = media.getFirst()) != null) {
                return ((long) first.getVideoDuration()) <= x8.U(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingToneVideoDurationLimit"), 300L) && (finderObject.getPermissionFlag() & 64) == 0;
            }
        }
        return false;
    }

    public static final String b(FeedData feedData, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('.');
        sb6.append(k(feedData != null ? feedData.getDescription() : null, 0, 0, 3, null));
        sb6.append('.');
        return sb6.toString();
    }

    public static final String c(j5 j5Var, int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('.');
        sb6.append(j5Var != null ? h(j5Var, false, 1, null) : null);
        sb6.append('.');
        return sb6.toString();
    }

    public static final String d(j5 j5Var, String tag, int i16) {
        kotlin.jvm.internal.o.g(j5Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        return tag + '.' + i16 + '.' + h(j5Var, false, 1, null);
    }

    public static final String e(j5 j5Var, boolean z16) {
        String strConcat;
        FinderItem feedObject;
        FinderObject feedObject2;
        StringBuilder sb6 = new StringBuilder("NIL.");
        String strL = null;
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null) {
            strL = i0.l(feedObject2);
        }
        sb6.append(strL);
        if (z16) {
            strConcat = ".".concat(ah0.v.t(j5Var != null ? j5Var.getItemId() : 0L));
        } else {
            strConcat = "";
        }
        sb6.append(strConcat);
        return sb6.toString();
    }

    public static final String f(ha haVar) {
        q04 q04Var;
        FeedData feedData;
        int position = (haVar == null || (feedData = haVar.f424940f) == null) ? -1 : feedData.getPosition();
        String strK = k((haVar == null || (q04Var = haVar.f424938d) == null) ? null : q04Var.getString(9), 0, 0, 3, null);
        if (haVar == null) {
            return position + ".NULL_MEDIAINFO";
        }
        return position + '.' + k(haVar.f424940f.getDescription(), 0, 0, 3, null) + '.' + haVar.f424939e.g() + '.' + strK;
    }

    public static /* synthetic */ String g(FeedData feedData, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = feedData != null ? feedData.getPosition() : -1;
        }
        return b(feedData, i16);
    }

    public static /* synthetic */ String h(j5 j5Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return e(j5Var, z16);
    }

    public static final boolean i(BaseFinderFeed baseFinderFeed) {
        kotlin.jvm.internal.o.g(baseFinderFeed, "<this>");
        k12.b bVar = k12.b.f285577e;
        return !x8.K0(bVar.A()) && baseFinderFeed.getFeedObject().field_username.equals(bVar.A());
    }

    public static final boolean j(BaseFinderFeed baseFinderFeed, Context context) {
        kotlin.jvm.internal.o.g(baseFinderFeed, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        String strE = np2.c.e(context);
        String strS = w1.s();
        if (strE.length() > 0) {
            FinderContact contact = baseFinderFeed.getFeedObject().getFeedObject().getContact();
            if (kotlin.jvm.internal.o.b(contact != null ? contact.getUsername() : null, strE)) {
                return true;
            }
        }
        kotlin.jvm.internal.o.d(strS);
        if (strS.length() > 0) {
            FinderContact contact2 = baseFinderFeed.getFeedObject().getFeedObject().getContact();
            if (kotlin.jvm.internal.o.b(contact2 != null ? contact2.getUsername() : null, strS)) {
                return true;
            }
        }
        return false;
    }

    public static String k(String str, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = 0;
        }
        if ((i18 & 2) != 0) {
            i17 = 4;
        }
        if (str == null || str.length() == 0) {
            return "";
        }
        int i19 = i17 + i16;
        int length = str.length();
        if (i19 > length) {
            i19 = length;
        }
        String strSubstring = str.substring(i16, i19);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String l(d stage, int i16, j5 j5Var) {
        kotlin.jvm.internal.o.g(stage, "stage");
        return "FeedLifeStage." + stage.name() + '.' + c(j5Var, i16);
    }
}
