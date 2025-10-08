package pm2;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes13.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final dm.l a(FinderItem finderItem, dm.j taskCallback, String name, String mediaId, String str, String str2, int i16, int i17, int i18, String str3, di5.l lVar) {
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        kotlin.jvm.internal.o.g(taskCallback, "taskCallback");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        dm.l lVar2 = new dm.l();
        lVar2.f214947d = name;
        lVar2.f214949f = taskCallback;
        lVar2.field_mediaId = mediaId;
        lVar2.field_fullpath = str;
        lVar2.field_thumbpath = str2;
        lVar2.field_talker = "";
        boolean z16 = true;
        lVar2.field_needStorage = true;
        lVar2.field_priority = 2;
        lVar2.field_bzScene = 2;
        lVar2.field_appType = 251;
        lVar2.field_fileType = i16;
        lVar2.A = i17;
        lVar2.B = i18;
        lVar2.N = qm2.j.f338101a.g(finderItem.getFeedObject());
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            lVar2.N += str3;
        }
        if (lVar != null) {
            lVar.invoke(lVar2);
        }
        return lVar2;
    }
}
