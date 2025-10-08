package jq0;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.MCReferenceLineView;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a */
    public final MCReferenceLineView f282072a;

    /* renamed from: b */
    public final TextView f282073b;

    /* renamed from: c */
    public final HashMap f282074c;

    /* renamed from: d */
    public final float f282075d;

    /* renamed from: e */
    public final l f282076e;

    public n(MCReferenceLineView mcReferenceLineView, TextView mcReferenceTipTextView) {
        kotlin.jvm.internal.o.g(mcReferenceLineView, "mcReferenceLineView");
        kotlin.jvm.internal.o.g(mcReferenceTipTextView, "mcReferenceTipTextView");
        this.f282072a = mcReferenceLineView;
        this.f282073b = mcReferenceTipTextView;
        this.f282074c = new HashMap();
        this.f282075d = js4.m.a(mcReferenceTipTextView.getContext()).getDimension(R.dimen.df);
        this.f282076e = new l(this);
    }

    public final s a(q drawType) {
        kotlin.jvm.internal.o.g(drawType, "drawType");
        s sVar = (s) this.f282074c.get(drawType);
        return sVar == null ? b(drawType) : sVar;
    }

    public final s b(q drawType) {
        s kVar;
        kotlin.jvm.internal.o.g(drawType, "drawType");
        int iOrdinal = drawType.ordinal();
        l lVar = this.f282076e;
        MCReferenceLineView mCReferenceLineView = this.f282072a;
        if (iOrdinal == 0) {
            Context context = mCReferenceLineView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kVar = new k(context, lVar);
        } else if (iOrdinal == 1) {
            Context context2 = mCReferenceLineView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            kVar = new t(context2, lVar);
        } else if (iOrdinal == 2) {
            Context context3 = mCReferenceLineView.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            kVar = new b(context3, lVar);
        } else if (iOrdinal == 3) {
            Context context4 = mCReferenceLineView.getContext();
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            kVar = new g(context4, lVar);
        } else {
            if (iOrdinal != 4) {
                throw new oh5.j();
            }
            Context context5 = mCReferenceLineView.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            kVar = new p(context5, lVar);
        }
        this.f282074c.put(drawType, kVar);
        mCReferenceLineView.getClass();
        ArrayList arrayList = mCReferenceLineView.f65584d;
        if (!arrayList.contains(kVar)) {
            arrayList.add(kVar);
        }
        return kVar;
    }

    public final void c(q drawType) {
        kotlin.jvm.internal.o.g(drawType, "drawType");
        HashMap map = this.f282074c;
        s sVar = (s) map.get(drawType);
        if (sVar != null) {
            MCReferenceLineView mCReferenceLineView = this.f282072a;
            mCReferenceLineView.getClass();
            mCReferenceLineView.f65584d.remove(sVar);
        }
        map.remove(drawType);
    }
}
