package com.tencent.mm.plugin.finder.assist;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes2.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bo2.q f96784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f96785e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ VASActivity f96786f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(bo2.q qVar, di5.a aVar, VASActivity vASActivity) {
        super(0);
        this.f96784d = qVar;
        this.f96785e = aVar;
        this.f96786f = vASActivity;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        FinderDraggableLayout.b(this.f96784d, false, null, false, null, 15, null);
        di5.a aVar = this.f96785e;
        if (aVar != null) {
            aVar.invoke();
        }
        VASActivity vASActivity = this.f96786f;
        FinderProfileUI finderProfileUI = vASActivity instanceof FinderProfileUI ? (FinderProfileUI) vASActivity : null;
        if (finderProfileUI != null) {
            finderProfileUI.f103740r = null;
        }
        return oh5.f0.f319900a;
    }
}
