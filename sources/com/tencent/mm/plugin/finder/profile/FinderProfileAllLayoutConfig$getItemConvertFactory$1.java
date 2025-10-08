package com.tencent.mm.plugin.finder.profile;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.convert.br;
import com.tencent.mm.plugin.finder.convert.hs;
import com.tencent.mm.plugin.finder.convert.ir;
import com.tencent.mm.plugin.finder.convert.is;
import com.tencent.mm.plugin.finder.convert.k2;
import com.tencent.mm.plugin.finder.convert.kr;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.mq;
import com.tencent.mm.plugin.finder.convert.qq;
import com.tencent.mm.plugin.finder.convert.qs;
import com.tencent.mm.plugin.finder.convert.rq;
import com.tencent.mm.plugin.finder.convert.sq;
import com.tencent.mm.plugin.finder.convert.uq;
import com.tencent.mm.plugin.finder.convert.xq;
import com.tencent.mm.plugin.finder.convert.yr;
import com.tencent.mm.plugin.finder.convert.zq;
import com.tencent.mm.plugin.finder.playlist.c2;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import sf2.b5;
import sf2.c4;
import sf2.d4;
import sf2.d5;
import sf2.e5;
import sf2.m0;
import sf2.o0;
import sf2.o2;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/profile/FinderProfileAllLayoutConfig$getItemConvertFactory$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileAllLayoutConfig$getItemConvertFactory$1 implements c75.s {
    final /* synthetic */ di5.l $extraMap;
    final /* synthetic */ d this$0;

    public FinderProfileAllLayoutConfig$getItemConvertFactory$1(d dVar, di5.l lVar) {
        this.this$0 = dVar;
        this.$extraMap = lVar;
    }

    @Override // c75.s
    public c75.r getItemConvert(int type) {
        c75.r rVar;
        if (type == 4 || type == 9 || type == 2) {
            ir irVar = new ir(true, null, true, 0, 10, null);
            irVar.G = Boolean.valueOf(this.this$0.f116410c);
            return irVar;
        }
        if (type == 628) {
            kr krVar = new kr();
            krVar.f98221q = Boolean.valueOf(this.this$0.f116410c);
            return krVar;
        }
        if (type == 629) {
            kr krVar2 = new kr();
            krVar2.f98221q = Boolean.valueOf(this.this$0.f116410c);
            return krVar2;
        }
        if (type == b5.class.hashCode()) {
            return new is();
        }
        if (type == o2.class.hashCode()) {
            return new hs();
        }
        if (type == kj2.b.class.hashCode()) {
            return new qq();
        }
        if (type == kj2.a.class.hashCode()) {
            return new mq();
        }
        if (type == com.tencent.mm.plugin.finder.playlist.e.class.hashCode()) {
            return new c2();
        }
        if (type == d4.class.hashCode()) {
            return new rq();
        }
        if (type == c4.class.hashCode()) {
            return new sq();
        }
        if (type == e5.class.hashCode()) {
            return new br();
        }
        if (type == d5.class.hashCode()) {
            return new zq();
        }
        if (type == m0.class.getName().hashCode()) {
            Activity context = this.this$0.f116408a;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (context instanceof AppCompatActivity) {
                return new com.tencent.mm.plugin.finder.convert.c2(context, ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername(), d.f(this.this$0));
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        if (type == nj2.c.class.hashCode()) {
            return new qs(this.this$0.f116410c);
        }
        if (type == qi2.m.class.hashCode()) {
            return new yr(true, this.this$0.f116411d);
        }
        if (type == o0.class.getName().hashCode()) {
            Activity context2 = this.this$0.f116408a;
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (context2 instanceof AppCompatActivity) {
                return new k2(((n2) zVar2.a((AppCompatActivity) context2).a(n2.class)).getUsername(), d.f(this.this$0));
            }
            throw new IllegalStateException("Check failed.".toString());
        }
        if (type == kj2.c.class.hashCode()) {
            return new xq();
        }
        if (type == c42.a.class.hashCode()) {
            return new uq();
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
}
