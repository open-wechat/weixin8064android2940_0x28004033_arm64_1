package xj2;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f424149d;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f424149d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r8, int r9) {
        /*
            r7 = this;
            xj2.i r8 = (xj2.i) r8
            java.lang.String r0 = "vh"
            kotlin.jvm.internal.o.g(r8, r0)
            if (r9 < 0) goto L11
            int r0 = r7.getItemCount()
            if (r9 >= r0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            java.lang.String r1 = "FinderLiveReplayViewCallback"
            r2 = 0
            if (r0 == 0) goto L22
            java.util.ArrayList r0 = r7.f424149d
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.get(r9)
            xd2.m r0 = (xd2.m) r0
            goto L39
        L22:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "getData invalid pos:"
            r0.<init>(r3)
            r0.append(r9)
            r3 = 33
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
        L38:
            r0 = r2
        L39:
            android.view.View r3 = r8.itemView
            r4 = 2131306669(0x7f0928ad, float:1.8231544E38)
            android.view.View r3 = r3.findViewById(r4)
            com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout r3 = (com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "replay_step2-1:bind view,"
            r4.<init>(r5)
            if (r0 == 0) goto L54
            com.tencent.mm.live.api.LiveConfig r5 = r0.f422690d
            if (r5 == 0) goto L54
            java.lang.String r5 = r5.f64552t
            goto L55
        L54:
            r5 = r2
        L55:
            r4.append(r5)
            r5 = 32
            r4.append(r5)
            if (r0 == 0) goto L66
            com.tencent.mm.live.api.LiveConfig r5 = r0.f422690d
            if (r5 == 0) goto L66
            java.lang.String r5 = r5.K
            goto L67
        L66:
            r5 = r2
        L67:
            r4.append(r5)
            java.lang.String r5 = ",pos:"
            r4.append(r5)
            r4.append(r9)
            java.lang.String r9 = "(itemCount:"
            r4.append(r9)
            int r9 = r7.getItemCount()
            r4.append(r9)
            java.lang.String r9 = "),liveId:"
            r4.append(r9)
            if (r0 == 0) goto L90
            com.tencent.mm.live.api.LiveConfig r9 = r0.f422690d
            if (r9 == 0) goto L90
            long r5 = r9.f64540e
            java.lang.Long r9 = java.lang.Long.valueOf(r5)
            goto L91
        L90:
            r9 = r2
        L91:
            r4.append(r9)
            java.lang.String r9 = ",viewHolder:"
            r4.append(r9)
            int r8 = r8.hashCode()
            r4.append(r8)
            java.lang.String r8 = ",pluginLayout:"
            r4.append(r8)
            int r8 = r3.hashCode()
            r4.append(r8)
            java.lang.String r8 = ",size:"
            r4.append(r8)
            int r8 = r3.getPluginSize()
            r4.append(r8)
            r8 = 125(0x7d, float:1.75E-43)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r2)
            if (r0 == 0) goto Lca
            r3.bindData(r0)
            goto Lcf
        Lca:
            java.lang.String r8 = "bind view err: data is null!!!"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r8, r2)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.j.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup vg6, int i16) {
        kotlin.jvm.internal.o.g(vg6, "vg");
        View viewInflate = View.inflate(vg6.getContext(), R.layout.ayd, null);
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = (FinderLiveReplayPluginLayout) viewInflate.findViewById(R.id.fk9);
        viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        i iVar = new i(this, viewInflate);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "replay_step0-0 onCreateViewHolder viewHolder:" + iVar.hashCode() + ",pluginLayout:" + finderLiveReplayPluginLayout.hashCode() + ",size:" + finderLiveReplayPluginLayout.getPluginSize() + '}', null);
        return iVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(h3 h3Var) {
        i holder = (i) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "onViewDetachedFromWindow, " + holder.hashCode(), null);
        super.onViewDetachedFromWindow(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        v(itemView);
    }

    public final void v(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    childAt.animate().cancel();
                    if (childAt.hasTransientState()) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "[protectViewItemRecycleHealthy] child=" + childAt, null);
                    }
                    v(childAt);
                }
            }
            view.animate().cancel();
        }
    }
}
