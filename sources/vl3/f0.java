package vl3;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import dz0.w8;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import nt0.b2;
import oe2.p4;
import pp2.f5;
import pp2.k4;
import wq4.q04;
import y00.u0;
import y00.v0;
import yq4.p0;

/* loaded from: classes9.dex */
public final class f0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f384317e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f384318f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.p f384319g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.p f384320h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.q f384321i;

    /* renamed from: m, reason: collision with root package name */
    public final Set f384322m;

    /* renamed from: n, reason: collision with root package name */
    public final u0 f384323n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f384324o;

    public f0(int i16, di5.p onClickAuthor, di5.p onClickUse, di5.p onClickListen, di5.q onPlayStateChange) {
        kotlin.jvm.internal.o.g(onClickAuthor, "onClickAuthor");
        kotlin.jvm.internal.o.g(onClickUse, "onClickUse");
        kotlin.jvm.internal.o.g(onClickListen, "onClickListen");
        kotlin.jvm.internal.o.g(onPlayStateChange, "onPlayStateChange");
        this.f384317e = i16;
        this.f384318f = onClickAuthor;
        this.f384319g = onClickUse;
        this.f384320h = onClickListen;
        this.f384321i = onPlayStateChange;
        this.f384322m = new LinkedHashSet();
        ((w8) ((v0) n0.c(v0.class))).getClass();
        this.f384323n = new nk2.b();
        this.f384324o = b2.X();
    }

    @Override // c75.r
    public int e() {
        int i16 = this.f384317e;
        return (i16 == 1 || i16 == 2 || i16 != 3) ? R.layout.ch_ : R.layout.cgz;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        FinderObject finderObject;
        boolean z17;
        FinderThumbPlayerProxy finderThumbPlayerProxy;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        FinderThumbPlayerProxy finderThumbPlayerProxy2;
        yq4.f fVar;
        cm3.i iVarA;
        CharSequence string;
        String str;
        g item = (g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        item.getItemId();
        Objects.toString(list != null ? list.get(0) : null);
        boolean z18 = list == null || list.isEmpty();
        di5.q qVar = this.f384321i;
        if (z18) {
            yq4.n0 n0Var = item.f384325d;
            yq4.g gVar = n0Var.f438786f;
            if (gVar != null && (fVar = gVar.f438729d) != null && (iVarA = xl3.d.a(fVar.f438718d)) != null) {
                holder.q(R.id.m5x, es2.q.d(fs2.i.e(iVarA.f25284i, item.f384328g, false, false)).f233078a);
                ImageView imageView = (ImageView) holder.n(R.id.m4p);
                if (imageView != null) {
                    ((f5) n0.c(f5.class)).getClass();
                    b32.l.f11570a.e(iVarA.f25286k, imageView, iVarA.e());
                }
                int i18 = gVar.f438743u;
                Context context = holder.f20431e;
                if (i18 == 1) {
                    string = context.getString(R.string.cvk, Long.valueOf(gVar.f438741s));
                } else if (i18 == 2) {
                    string = context.getString(R.string.cvl, ((w6) ((f5) n0.c(f5.class))).Jg((int) gVar.f438737o));
                } else if (i18 != 3) {
                    string = context.getString(R.string.cvl, ((w6) ((f5) n0.c(f5.class))).Jg((int) gVar.f438737o));
                } else {
                    x90.x xVar = (x90.x) n0.c(x90.x.class);
                    p0 p0Var = gVar.f438744v;
                    if (p0Var == null || (str = p0Var.f438797d) == null) {
                        str = "";
                    }
                    ((w90.e) xVar).getClass();
                    string = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
                }
                TextView textView = (TextView) holder.n(R.id.lo7);
                if (textView != null) {
                    textView.setText(string);
                }
                TextView textView2 = (TextView) holder.n(R.id.lo7);
                if (textView2 != null) {
                    kotlin.jvm.internal.o.d(string);
                    textView2.setVisibility(string.length() > 0 ? 0 : 8);
                }
                int i19 = (int) gVar.f438737o;
                TextView textView3 = (TextView) holder.n(R.id.m5y);
                if (textView3 != null) {
                    textView3.setText(context.getString(R.string.cvl, ((w6) ((f5) n0.c(f5.class))).Jg(i19)));
                    textView3.setVisibility(i19 > 0 ? 0 : 8);
                }
                holder.q(R.id.m4y, iVarA.f25285j);
                holder.n(R.id.m4y).setOnClickListener(new v(this, holder, item));
                holder.n(R.id.m4y).setClickable(true);
                holder.n(R.id.opo).setOnClickListener(new x(this, holder, item));
                if (n0Var.f438791n != null) {
                    holder.s(R.id.q1w, 0);
                    holder.n(R.id.q1w).setOnClickListener(new z(this, holder, item));
                } else {
                    holder.s(R.id.q1w, 8);
                }
                if (this.f384324o) {
                    holder.s(R.id.q1w, 8);
                }
            }
            boolean z19 = item.f384326e;
            cm3.i iVarA2 = xl3.d.a(item.getItemId());
            if (iVarA2 != null && (finderObject = iVarA2.f25279d) != null) {
                u0 u0Var = this.f384323n;
                View viewN = holder.n(R.id.f42966m63);
                kotlin.jvm.internal.o.f(viewN, "getView(...)");
                FrameLayout frameLayout = (FrameLayout) viewN;
                View viewN2 = holder.n(R.id.m4p);
                kotlin.jvm.internal.o.f(viewN2, "getView(...)");
                ImageView imageView2 = (ImageView) viewN2;
                ((nk2.b) u0Var).getClass();
                long id6 = finderObject.getId();
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                if (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) {
                    z17 = true;
                    finderThumbPlayerProxy = null;
                } else {
                    q04 q04VarI = cl2.z.i(finderMedia);
                    p4 p4VarC = ej2.h.f221756a.c(id6, q04VarI, false);
                    FeedData feedDataB = FeedData.Companion.b(FinderItem.Companion.a(finderObject, finderObject.getObjectType()));
                    if (frameLayout.getChildCount() == 0) {
                        Context context2 = frameLayout.getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        finderThumbPlayerProxy2 = new FinderThumbPlayerProxy(context2);
                        frameLayout.addView(finderThumbPlayerProxy2, new FrameLayout.LayoutParams(-1, -1));
                    } else {
                        View childAt = frameLayout.getChildAt(0);
                        kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy");
                        finderThumbPlayerProxy2 = (FinderThumbPlayerProxy) childAt;
                        if (kotlin.jvm.internal.o.b(p4VarC.m(), finderThumbPlayerProxy2.getVideoMediaId())) {
                            finderThumbPlayerProxy2.pause();
                        } else {
                            finderThumbPlayerProxy2.stop();
                        }
                    }
                    if (!kotlin.jvm.internal.o.b(p4VarC.m(), finderThumbPlayerProxy2.getVideoMediaId())) {
                        if (q04VarI.getFloat(4) > 0.0f && q04VarI.getFloat(5) > 0.0f && q04VarI.getFloat(4) / q04VarI.getFloat(5) > 0.75f) {
                            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            finderThumbPlayerProxy2.setScaleType(k1.CONTAIN);
                        } else {
                            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            finderThumbPlayerProxy2.setScaleType(k1.COVER);
                        }
                        finderThumbPlayerProxy2.setLoop(true);
                        finderThumbPlayerProxy2.v(p4VarC, false, feedDataB);
                        finderThumbPlayerProxy2.D();
                    }
                    m2.j("MicroMsg.FinderVideoPlayHelper", "onBindViewHolder feedId:" + id6 + ", mediaId:" + finderThumbPlayerProxy2.getVideoMediaId() + ", isPlay:" + z19, null);
                    finderThumbPlayerProxy2.setVideoPlayLifecycle(new nk2.a(imageView2));
                    imageView2.setVisibility(0);
                    if (z19) {
                        z17 = true;
                        finderThumbPlayerProxy2.setLoop(true);
                        finderThumbPlayerProxy2.setVideoViewFocused(true);
                        k4.o(finderThumbPlayerProxy2, null, 1, null);
                    } else {
                        z17 = true;
                    }
                    finderThumbPlayerProxy = finderThumbPlayerProxy2;
                }
                ah0.v.K("MicroMsg.RingtoneConverter", z17, new a0(finderThumbPlayerProxy, this));
            }
            if (item.f384326e) {
                qVar.invoke(Integer.valueOf(i16), Boolean.TRUE, item);
            }
        } else {
            Object objG0 = ph5.n0.g0(list);
            kotlin.jvm.internal.o.e(objG0, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) objG0).booleanValue();
            item.f384326e = zBooleanValue;
            ah0.v.K("MicroMsg.RingtoneConverter", true, new b0(this, holder, zBooleanValue));
            qVar.invoke(Integer.valueOf(i16), Boolean.valueOf(zBooleanValue), item);
        }
        n(item, holder);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        ah0.v.K("MicroMsg.RingtoneConverter", true, new c0(this));
    }

    @Override // c75.r
    public void k(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        g gVar = (g) holder.f20435i;
        int adapterPosition = holder.getAdapterPosition();
        if (gVar.f384326e) {
            gVar.f384326e = false;
            ah0.v.K("MicroMsg.RingtoneConverter", true, new d0(this, holder));
            this.f384321i.invoke(Integer.valueOf(adapterPosition), Boolean.FALSE, null);
        }
        n(gVar, holder);
    }

    @Override // c75.r
    public void l(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ah0.v.K("MicroMsg.RingtoneConverter", true, new e0(this, holder));
    }

    public final void n(g gVar, s0 s0Var) {
        boolean z16 = gVar.f384326e;
        s0Var.s(R.id.m4s, z16 ? 4 : 0);
        MMAnimateView mMAnimateView = (MMAnimateView) s0Var.n(R.id.m4r);
        mMAnimateView.setVisibility(z16 ? 0 : 4);
        if (!z16) {
            mMAnimateView.y();
            return;
        }
        mMAnimateView.y();
        mMAnimateView.setImageFilePath(tl3.f0.f365501a.d(tl3.f0.f365511k));
        mMAnimateView.x();
    }
}
