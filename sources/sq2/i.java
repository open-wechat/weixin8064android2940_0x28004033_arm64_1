package sq2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import sf2.r1;

/* loaded from: classes2.dex */
public abstract class i {
    public static final FinderItem a(MegaVideoFeedInfo megaVideoFeedInfo) {
        FinderObject finderObjectB = b(megaVideoFeedInfo);
        if (finderObjectB == null) {
            return null;
        }
        return FinderItem.Companion.a(finderObjectB, 0);
    }

    public static final FinderObject b(MegaVideoFeedInfo megaVideoFeedInfo) {
        byte[] finderObjectData = megaVideoFeedInfo != null ? megaVideoFeedInfo.getFinderObjectData() : null;
        if (finderObjectData == null) {
            return null;
        }
        if (finderObjectData.length == 0) {
            return null;
        }
        FinderObject finderObject = new FinderObject();
        finderObject.parseFrom(finderObjectData);
        return finderObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final sf2.r1 c(com.tencent.mm.plugin.finder.storage.FinderItem r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r5, r0)
            sf2.r1 r0 = new sf2.r1
            r0.<init>(r5)
            b32.s1 r1 = r0.getContact()
            r2 = 0
            if (r1 == 0) goto L2b
            b32.s1 r1 = r0.getContact()
            if (r1 == 0) goto L1c
            java.lang.String r1 = r1.O0()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            if (r1 == 0) goto L28
            int r1 = r1.length()
            if (r1 != 0) goto L26
            goto L28
        L26:
            r1 = 0
            goto L29
        L28:
            r1 = 1
        L29:
            if (r1 == 0) goto L5e
        L2b:
            b32.s1 r1 = new b32.s1
            r1.<init>()
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r5.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderContact r3 = r3.getContact()
            if (r3 == 0) goto L3f
            java.lang.String r3 = r3.getUsername()
            goto L40
        L3f:
            r3 = r2
        L40:
            java.lang.String r4 = ""
            if (r3 != 0) goto L45
            r3 = r4
        L45:
            r1.field_username = r3
            com.tencent.mm.protocal.protobuf.FinderObject r5 = r5.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderContact r5 = r5.getContact()
            if (r5 == 0) goto L55
            java.lang.String r2 = r5.getNickname()
        L55:
            if (r2 != 0) goto L58
            goto L59
        L58:
            r4 = r2
        L59:
            r1.field_nickname = r4
            r0.P0(r1)
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.i.c(com.tencent.mm.plugin.finder.storage.FinderItem):sf2.r1");
    }

    public static final r1 d(MegaVideoFeedInfo megaVideoFeedInfo) {
        FinderItem finderItemA = a(megaVideoFeedInfo);
        if (finderItemA == null) {
            return null;
        }
        return c(finderItemA);
    }
}
