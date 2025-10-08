package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.Set;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\"\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderManagementUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Landroid/view/View;", "q", "Landroid/view/View;", "getNotSeeHim", "()Landroid/view/View;", "setNotSeeHim", "(Landroid/view/View;)V", "notSeeHim", "r", "getNotSeeAccount", "setNotSeeAccount", "notSeeAccount", "s", "getNotSeeMine", "setNotSeeMine", "notSeeMine", "t", "getPersonalizeSetting", "setPersonalizeSetting", "personalizeSetting", "u", "getInteractiveInfo", "setInteractiveInfo", "interactiveInfo", BaseSwitches.V, "getLiveRoleGroup", "setLiveRoleGroup", "liveRoleGroup", "x", "getFinderTitle", "setFinderTitle", "finderTitle", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderManagementUI extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public View notSeeHim;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public View notSeeAccount;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public View notSeeMine;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public View personalizeSetting;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public View interactiveInfo;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public View liveRoleGroup;

    /* renamed from: w, reason: collision with root package name */
    public boolean f120952w;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public View finderTitle;

    /* renamed from: y, reason: collision with root package name */
    public boolean f120954y;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b8w;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{d05.a0.a(kotlin.jvm.internal.i0.a(pp2.v7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.r7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.u7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.v6.class))});
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x060c  */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 1715
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderManagementUI.onCreate(android.os.Bundle):void");
    }

    public final void setFinderTitle(View view) {
        this.finderTitle = view;
    }

    public final void setInteractiveInfo(View view) {
        this.interactiveInfo = view;
    }

    public final void setLiveRoleGroup(View view) {
        this.liveRoleGroup = view;
    }

    public final void setNotSeeAccount(View view) {
        this.notSeeAccount = view;
    }

    public final void setNotSeeHim(View view) {
        this.notSeeHim = view;
    }

    public final void setNotSeeMine(View view) {
        this.notSeeMine = view;
    }

    public final void setPersonalizeSetting(View view) {
        this.personalizeSetting = view;
    }
}
