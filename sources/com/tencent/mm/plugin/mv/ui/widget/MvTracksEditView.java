package com.tencent.mm.plugin.mv.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import cc4.m;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import ib3.i;
import is4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ji5.k;
import ji5.p;
import kb3.a0;
import kb3.d;
import kb3.e;
import kb3.g0;
import kb3.h;
import kb3.o;
import kb3.q;
import kb3.r;
import kb3.s;
import kb3.t;
import kb3.u;
import kb3.x;
import kb3.y;
import kotlin.Metadata;
import ph5.d0;
import ph5.p0;
import ph5.x0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u001a>?B\u001d\b\u0007\u0012\u0006\u00109\u001a\u000208\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u00a2\u0006\u0004\b<\u0010=R\"\u0010\n\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u00038\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0005\u001a\u0004\b\u0018\u0010\u0007R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010*\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\"8F\u00a2\u0006\u0006\u001a\u0004\b4\u0010'R\u0014\u00107\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b6\u0010\u0007\u00a8\u0006@"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/widget/MvTracksEditView;", "Landroid/widget/FrameLayout;", "Lkb3/h;", "", "h", "I", "getSelectedIndex", "()I", "setSelectedIndex", "(I)V", "selectedIndex", "i", "getDraggingIndex", "setDraggingIndex", "draggingIndex", "Lib3/i;", "n", "Lib3/i;", "getThumbLoader", "()Lib3/i;", "setThumbLoader", "(Lib3/i;)V", "thumbLoader", "o", "getSpaceSize", "spaceSize", "Lkb3/u;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lkb3/u;", "getCallback", "()Lkb3/u;", "setCallback", "(Lkb3/u;)V", "callback", "", "value", ExifInterface.LONGITUDE_EAST, "J", "getVideoProgress", "()J", "setVideoProgress", "(J)V", "videoProgress", "", "Lcc4/a;", "getTracks", "()Ljava/util/List;", "tracks", "", "getWidthPerMills", "()F", "widthPerMills", "getFillingDuration", "fillingDuration", "getFillingWidth", "fillingWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "kb3/v", "kb3/x", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MvTracksEditView extends FrameLayout implements h {
    public static final /* synthetic */ int F = 0;

    /* renamed from: A */
    public u callback;
    public long B;
    public long C;
    public int D;

    /* renamed from: E */
    public long videoProgress;

    /* renamed from: d */
    public final RecyclerView f143190d;

    /* renamed from: e */
    public final AppCompatImageView f143191e;

    /* renamed from: f */
    public final int f143192f;

    /* renamed from: g */
    public final o f143193g;

    /* renamed from: h, reason: from kotlin metadata */
    public int selectedIndex;

    /* renamed from: i, reason: from kotlin metadata */
    public int draggingIndex;

    /* renamed from: m */
    public List f143196m;

    /* renamed from: n, reason: from kotlin metadata */
    public i thumbLoader;

    /* renamed from: o, reason: from kotlin metadata */
    public final int spaceSize;

    /* renamed from: p */
    public float f143199p;

    /* renamed from: q */
    public float f143200q;

    /* renamed from: r */
    public float f143201r;

    /* renamed from: s */
    public boolean f143202s;

    /* renamed from: t */
    public final d f143203t;

    /* renamed from: u */
    public final e f143204u;

    /* renamed from: v */
    public final LinearLayoutManager f143205v;

    /* renamed from: w */
    public final a0 f143206w;

    /* renamed from: x */
    public long f143207x;

    /* renamed from: y */
    public long f143208y;

    /* renamed from: z */
    public final int f143209z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvTracksEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.selectedIndex = -1;
        this.draggingIndex = -1;
        this.f143196m = p0.f327427d;
        this.spaceSize = a.b(context, 4);
        d dVar = new d();
        this.f143203t = dVar;
        e eVar = new e(context);
        this.f143204u = eVar;
        a0 a0Var = new a0(context);
        this.f143206w = a0Var;
        f1 f1Var = new f1(new x(this));
        this.f143209z = ViewConfiguration.get(context).getScaledTouchSlop();
        this.D = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sa3.u.f354269a);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        float f16 = 48;
        this.f143192f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) (getResources().getDisplayMetrics().density * f16));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) (getResources().getDisplayMetrics().density * f16));
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cn) + ((int) eVar.f288192g);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        this.f143191e = appCompatImageView;
        appCompatImageView.setImageDrawable(drawable);
        appCompatImageView.setVisibility(4);
        appCompatImageView.setElevation(getResources().getDimensionPixelSize(R.dimen.bl));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 1);
        layoutParams.topMargin = dimensionPixelSize;
        addView(appCompatImageView, layoutParams);
        RecyclerView recyclerView = new RecyclerView(context, null);
        this.f143190d = recyclerView;
        o oVar = new o(new q(this), this);
        this.f143193g = oVar;
        recyclerView.setAdapter(oVar);
        recyclerView.setItemAnimator(null);
        recyclerView.setPadding(0, dimensionPixelSize, 0, 0);
        addView(recyclerView, new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.df) + dimensionPixelSize, 16));
        eVar.f288198p = dVar;
        recyclerView.N(eVar);
        f1Var.h(recyclerView);
        recyclerView.N(new r(this));
        recyclerView.N(a0Var);
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        setClipToPadding(false);
        setClipChildren(false);
        g0 g0Var = new g0(context, new y(this));
        recyclerView.f(new s(this));
        recyclerView.P(new t(this, g0Var));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.f143205v = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    public final long a() {
        long j16;
        double width;
        float widthPerMills;
        RecyclerView recyclerView = this.f143190d;
        long j17 = 0;
        if (recyclerView.getChildCount() == 0) {
            return 0L;
        }
        int childCount = recyclerView.getChildCount();
        boolean z16 = false;
        View childAt = null;
        int iT0 = -1;
        for (int i16 = 0; i16 < childCount; i16++) {
            childAt = recyclerView.getChildAt(i16);
            iT0 = recyclerView.t0(childAt);
            if (iT0 != -1) {
                break;
            }
        }
        if (childAt == null || iT0 == -1) {
            m2.j("MicroMsg.MvTracksEditView", "computeProgress: not find view position", null);
            return this.B;
        }
        int itemViewType = this.f143205v.getItemViewType(childAt);
        float widthPerMills2 = (-childAt.getLeft()) / getWidthPerMills();
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                this.f143193g.getClass();
                int i17 = iT0 - 1;
                if (i17 >= 0 && i17 < getTracks().size()) {
                    z16 = true;
                }
                if (!z16) {
                    m2.j("MicroMsg.MvTracksEditView", "not find view " + iT0 + ' ' + i17, null);
                    return this.B;
                }
                j16 = getTracks().get(i17).f22836j;
                width = getWidth() / 2.0d;
                widthPerMills = getWidthPerMills();
            } else if (itemViewType == 4) {
                j16 = this.f143208y;
                width = getWidth() / 2.0d;
                widthPerMills = getWidthPerMills();
            }
            j17 = ((long) (width / widthPerMills)) + j16;
        }
        long j18 = (long) (j17 + widthPerMills2);
        this.B = j18;
        return j18;
    }

    public final void b() {
        long jG;
        long j16 = 0;
        for (cc4.a aVar : this.f143196m) {
            aVar.f22836j = j16;
            long j17 = aVar.f22831e;
            long j18 = aVar.f22830d;
            long j19 = (j17 - j18) + j16;
            long j26 = this.f143207x;
            if (j19 < j26) {
                jG = j17 - j18;
            } else {
                jG = p.g(j26 - j16, 0L, j17 - j18);
                aVar.f22831e = aVar.f22830d + jG;
            }
            j16 += jG;
        }
        this.f143208y = j16;
        this.f143206w.f288171s = j16 < this.f143207x;
        StringBuilder sb6 = new StringBuilder("computeTracksDuration: ");
        sb6.append(this.f143208y);
        sb6.append(", timeHelper:");
        d dVar = this.f143203t;
        sb6.append(dVar.f288184b);
        sb6.append(", ");
        sb6.append(dVar.f288185c);
        m2.j("MicroMsg.MvTracksEditView", sb6.toString(), null);
    }

    public final void c(int i16, boolean z16) {
        m2.j("MicroMsg.MvTracksEditView", "setTransitionStatus: index=" + i16 + ", enabled=" + z16, null);
        a0 a0Var = this.f143206w;
        if (z16 && !a0Var.f288169q.contains(Integer.valueOf(i16))) {
            a0Var.f288169q.add(Integer.valueOf(i16));
        } else {
            if (z16) {
                return;
            }
            a0Var.f288169q.remove(Integer.valueOf(i16));
        }
    }

    public final void d(int i16, long j16, long j17, boolean z16) {
        m2.j("MicroMsg.MvTracksEditView", "updateTrack: index=" + i16 + ", startTime=" + j16 + ", endTime=" + j17, null);
        cc4.a aVar = getTracks().get(i16);
        aVar.f22830d = j16;
        aVar.f22831e = j17;
        b();
        this.f143190d.C0();
        if (z16) {
            o oVar = this.f143193g;
            oVar.getClass();
            oVar.notifyItemChanged(i16 + 1);
        }
    }

    public final void e() {
        for (cc4.a aVar : this.f143196m) {
            float fB = aVar.b() * (aVar.f22827a / getWidthPerMills());
            aVar.f22832f = aVar.d() / fB;
            int iB = fi5.d.b((float) Math.ceil((aVar.d() / aVar.b()) / (aVar.f22827a / getWidthPerMills())));
            LinkedList linkedList = aVar.f22833g;
            linkedList.clear();
            k kVarL = p.l(0, iB);
            ArrayList arrayList = new ArrayList(d0.q(kVarL, 10));
            Iterator it = kVarL.iterator();
            while (it.hasNext()) {
                int iB2 = ((x0) it).b();
                m mVar = new m();
                mVar.f22880a = (long) (iB2 * fB);
                arrayList.add(mVar);
            }
            linkedList.addAll(arrayList);
        }
    }

    public final u getCallback() {
        return this.callback;
    }

    @Override // kb3.h
    public int getDraggingIndex() {
        return this.draggingIndex;
    }

    public final long getFillingDuration() {
        return Math.max(this.f143207x - this.f143208y, 0L);
    }

    @Override // kb3.h
    public int getFillingWidth() {
        return Math.max((int) (getFillingDuration() * getWidthPerMills()), 0);
    }

    @Override // kb3.h
    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // kb3.h
    public int getSpaceSize() {
        return this.spaceSize;
    }

    @Override // kb3.h
    public i getThumbLoader() {
        return this.thumbLoader;
    }

    @Override // kb3.h
    public List<cc4.a> getTracks() {
        return this.f143196m;
    }

    public final long getVideoProgress() {
        return this.videoProgress;
    }

    @Override // kb3.h
    public float getWidthPerMills() {
        return this.f143203t.f288185c;
    }

    public final void setCallback(u uVar) {
        this.callback = uVar;
    }

    public void setDraggingIndex(int i16) {
        this.draggingIndex = i16;
    }

    public void setSelectedIndex(int i16) {
        this.selectedIndex = i16;
    }

    public void setThumbLoader(i iVar) {
        this.thumbLoader = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setVideoProgress(long r8) {
        /*
            r7 = this;
            r7.videoProgress = r8
            androidx.recyclerview.widget.RecyclerView r0 = r7.f143190d
            int r1 = r0.getScrollState()
            r2 = 1
            r3 = -1
            r4 = 0
            if (r1 != 0) goto L41
            boolean r1 = r7.f143202s
            if (r1 != 0) goto L2a
            int r1 = r7.getDraggingIndex()
            if (r1 == r3) goto L19
            r1 = r2
            goto L1a
        L19:
            r1 = r4
        L1a:
            if (r1 != 0) goto L2a
            int r1 = r7.getSelectedIndex()
            if (r1 == r3) goto L24
            r1 = r2
            goto L25
        L24:
            r1 = r4
        L25:
            if (r1 == 0) goto L28
            goto L2a
        L28:
            r1 = r4
            goto L2b
        L2a:
            r1 = r2
        L2b:
            if (r1 != 0) goto L41
            long r5 = r7.a()
            long r5 = r8 - r5
            float r1 = (float) r5
            float r5 = r7.getWidthPerMills()
            float r1 = r1 * r5
            int r1 = (int) r1
            r0.scrollBy(r1, r4)
            kb3.e r0 = r7.f143204u
            r0.f288196n = r8
        L41:
            int r8 = r7.getSelectedIndex()
            if (r8 == r3) goto L48
            goto L49
        L48:
            r2 = r4
        L49:
            if (r2 == 0) goto L5a
            kb3.o r8 = r7.f143193g
            di5.l r8 = r8.f288238f
            if (r8 == 0) goto L5a
            long r0 = r7.videoProgress
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r8.invoke(r9)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView.setVideoProgress(long):void");
    }
}
