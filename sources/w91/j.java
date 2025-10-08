package w91;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f389879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f389880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f389881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f389882g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f389883h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, p pVar, String str, String str2, String str3, di5.l lVar2) {
        super(1);
        this.f389879d = pVar;
        this.f389880e = str;
        this.f389881f = str2;
        this.f389882g = str3;
        this.f389883h = lVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        p pVar = this.f389879d;
        if (view != null) {
            m2.j("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], bindFrameSetView ok, frameSetName: " + this.f389880e + ", frameSetRootPath: " + this.f389881f + ", frameSetData.len: " + this.f389882g.length(), null);
            this.f389883h.invoke(view);
        } else {
            m2.e("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], in starterBiz case, onRequestInsertCoverView, frameSetView is null", null);
        }
        return f0.f319900a;
    }
}
