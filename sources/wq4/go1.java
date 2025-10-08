package wq4;

/* loaded from: classes7.dex */
public class go1 extends com.tencent.mm.protobuf.e implements mo3 {
    public go1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "game_user_info_list", 8, true, ny2.class, null), com.tencent.mm.protobuf.j.b(3, "error_page", 8, false, aj1.class, null), com.tencent.mm.protobuf.j.c(4, "show_search_more_games", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "game_category_list", 8, true, ax2.class, null), com.tencent.mm.protobuf.j.c(7, "need_clear_client_local_cache", 7, false, Boolean.FALSE)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}
