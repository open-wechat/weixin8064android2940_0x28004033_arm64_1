package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import androidx.recyclerview.widget.h3;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;
import sf2.j5;

/* loaded from: classes2.dex */
public final class k extends WxRecyclerAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ArrayList data, boolean z16, final e eVar) {
        super(new c75.s() { // from class: com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoAdapter$Companion$defaultItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 4) {
                    return new ze2.m(eVar);
                }
                switch (type) {
                    case CdnLogic.kMediaTypeExposeImage /* 11000 */:
                        return new ze2.n();
                    case 11001:
                        return new ze2.r(eVar);
                    case 11002:
                        return new ze2.u(eVar);
                    case 11003:
                        return new cf2.b(eVar);
                    default:
                        j42.k.a("Finder.MegaVideo.MegaVideoAdapter", type);
                        return new l2();
                }
            }
        }, data, z16);
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // c75.n0
    public String g0(Exception e16, h3 h3Var, int i16, List payloads) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(e16, "e");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        j5 j5Var = (j5) holder.f20435i;
        if (j5Var instanceof BaseFinderFeed) {
            return j5Var.toString();
        }
        return "Feed[" + j5Var + "] is not BaseFinderFeed";
    }

    @Override // c75.n0
    public String h0(Exception e16, int i16) {
        kotlin.jvm.internal.o.g(e16, "e");
        m2.e("Finder.MegaVideo.MegaVideoAdapter", String.valueOf(e16.getMessage()), null);
        return super.h0(e16, i16);
    }
}
