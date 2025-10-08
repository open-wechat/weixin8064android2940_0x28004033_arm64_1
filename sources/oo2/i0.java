package oo2;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f321201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f321203f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context, SnsFinderVideoBackPreview snsFinderVideoBackPreview, FinderObject finderObject) {
        super(0);
        this.f321201d = context;
        this.f321202e = snsFinderVideoBackPreview;
        this.f321203f = finderObject;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f321201d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            SnsFinderVideoBackPreview snsFinderVideoBackPreview = this.f321202e;
            f fVar = snsFinderVideoBackPreview.finderDetailLoader;
            FinderObject finderObject = this.f321203f;
            fVar.c(finderObject);
            snsFinderVideoBackPreview.finderDetailLoader.a();
            snsFinderVideoBackPreview.createFinderPlayView(context, finderObject);
            if (snsFinderVideoBackPreview.enablePlay()) {
                snsFinderVideoBackPreview.playVideo();
            }
        }
        return oh5.f0.f319900a;
    }
}
