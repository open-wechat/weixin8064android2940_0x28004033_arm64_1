package com.tencent.mm.plugin.finder.feed.ui;

import java.util.LinkedList;
import wq4.ap2;
import wq4.go2;
import wq4.ho2;
import wq4.o41;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumTimelineUI f104870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(FinderAlbumTimelineUI finderAlbumTimelineUI) {
        super(0);
        this.f104870d = finderAlbumTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        ho2 ho2Var;
        o41 o41Var;
        ho2 ho2Var2;
        o41 o41Var2;
        int i16 = FinderAlbumTimelineUI.I;
        FinderAlbumTimelineUI finderAlbumTimelineUI = this.f104870d;
        int iD7 = finderAlbumTimelineUI.d7();
        if (iD7 != 10 && iD7 != 11) {
            if (iD7 != 14 || !finderAlbumTimelineUI.getIntent().hasExtra("STREAM_CARD_BUFFER")) {
                return null;
            }
            o41 o41Var3 = new o41();
            o41Var3.set(9, 14);
            o41Var3.set(2, new com.tencent.mm.protobuf.g(finderAlbumTimelineUI.getIntent().getByteArrayExtra("STREAM_CARD_BUFFER")));
            return new i(3, o41Var3);
        }
        if (finderAlbumTimelineUI.getIntent().hasExtra("STREAM_CARD")) {
            go2 go2VarF7 = finderAlbumTimelineUI.f7();
            if (go2VarF7 == null || (ho2Var2 = (ho2) go2VarF7.getCustom(23)) == null || (o41Var2 = (o41) ho2Var2.getCustom(2)) == null) {
                return null;
            }
            go2 go2VarF72 = finderAlbumTimelineUI.f7();
            o41Var2.set(2, go2VarF72 != null ? go2VarF72.getByteString(6) : null);
            return new i(1, o41Var2);
        }
        if (!finderAlbumTimelineUI.getIntent().hasExtra("STREAM_TXT_CARD")) {
            return null;
        }
        ap2 ap2Var = new ap2();
        ap2Var.parseFrom(finderAlbumTimelineUI.getIntent().getByteArrayExtra("STREAM_TXT_CARD"));
        LinkedList list = ap2Var.getList(4);
        if (list == null || (ho2Var = (ho2) list.get(((Number) ((oh5.n) finderAlbumTimelineUI.A).getValue()).intValue())) == null || (o41Var = (o41) ho2Var.getCustom(2)) == null) {
            return null;
        }
        return new i(2, o41Var);
    }
}
