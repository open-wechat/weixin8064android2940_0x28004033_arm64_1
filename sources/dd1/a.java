package dd1;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import o71.i0;

/* loaded from: classes8.dex */
public final class a implements v {

    /* renamed from: a */
    public final /* synthetic */ v f210198a;

    /* renamed from: b */
    public final /* synthetic */ Handler f210199b;

    public a(v vVar, Handler handler) {
        this.f210198a = vVar;
        this.f210199b = handler;
    }

    @Override // dd1.v
    public final m71.r a(b0 dataSource) {
        m71.r rVarA;
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        m2.j("MicroMsg.AppBrandExoThumbCompositeMediaPlayerProvider", "provide, LuggageExoMediaPlayer", null);
        v vVar = this.f210198a;
        return (vVar == null || (rVarA = vVar.a(dataSource)) == null) ? new i0(this.f210199b) : rVarA;
    }
}
