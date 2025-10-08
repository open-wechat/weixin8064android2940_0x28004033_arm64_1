package g32;

/* loaded from: classes2.dex */
public abstract class e3 {
    public static final void a(s2 s2Var, int i16, String tag) {
        kotlin.jvm.internal.o.g(s2Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "saveConfigWhenEnterFinderStreamEnter: tabType=" + i16 + ", headWording=" + s2Var.getString(3) + ", endWording=" + s2Var.getString(4) + ", prefetch_last_feed_count=" + s2Var.getInteger(8) + ", flow_card_prefetch_last_feed_count=" + s2Var.getInteger(25), null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_HEADER_WORDING_STRING_SYNC, s2Var.getString(3));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_FOOTER_WORDING_STRING_SYNC, s2Var.getString(4));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_PRELOAD_NUM_INT_SYNC, Integer.valueOf(s2Var.getInteger(8)));
        if (s2Var.getInteger(25) > 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TWO_FLOW_PRELOAD_NUM_INT_SYNC, Integer.valueOf(s2Var.getInteger(25)));
        }
    }
}
