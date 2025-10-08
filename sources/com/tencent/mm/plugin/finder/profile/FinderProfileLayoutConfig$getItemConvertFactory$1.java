package com.tencent.mm.plugin.finder.profile;

import com.tencent.mm.plugin.finder.convert.ir;
import com.tencent.mm.plugin.finder.convert.is;
import com.tencent.mm.plugin.finder.convert.kr;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.qr;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import sf2.b5;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/profile/FinderProfileLayoutConfig$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileLayoutConfig$getItemConvertFactory$1 implements c75.s {
    final /* synthetic */ di5.l $extraMap;
    final /* synthetic */ h this$0;

    public FinderProfileLayoutConfig$getItemConvertFactory$1(h hVar, di5.l lVar) {
        this.this$0 = hVar;
        this.$extraMap = lVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        c75.r rVar;
        boolean z16 = true;
        if (type != 4 && type != 9 && type != 2) {
            z16 = false;
        }
        if (!z16) {
            if (type == b5.class.hashCode()) {
                return new is();
            }
            di5.l lVar = this.$extraMap;
            if (lVar != null && (rVar = (c75.r) lVar.invoke(Integer.valueOf(type))) != null) {
                return rVar;
            }
            this.this$0.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.o("FinderGridLayoutConfig", "type invalid", new Object[0]);
            return new l2();
        }
        h hVar = this.this$0;
        if (!hVar.f116465f) {
            qr qrVar = new qr();
            qrVar.A = Boolean.valueOf(this.this$0.f116461b);
            return qrVar;
        }
        if (hVar.f116462c == 2) {
            kr krVar = new kr();
            krVar.f98221q = Boolean.valueOf(hVar.f116461b);
            return krVar;
        }
        ir irVar = new ir(hVar.f116463d, null, hVar.f116464e, hVar.f116466g, 2, null);
        irVar.G = Boolean.valueOf(hVar.f116461b);
        return irVar;
    }
}
