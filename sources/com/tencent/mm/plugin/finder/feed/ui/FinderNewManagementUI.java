package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.FinderNewSettingPrivacyPreference;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import wq4.k91;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b2\u00103R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR$\u0010)\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR$\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR$\u00101\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\b\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Landroid/view/View;", "q", "Landroid/view/View;", "getContinueWatchSetting", "()Landroid/view/View;", "setContinueWatchSetting", "(Landroid/view/View;)V", "continueWatchSetting", "r", "getNotSeeHim", "setNotSeeHim", "notSeeHim", "s", "getNotSeeAccount", "setNotSeeAccount", "notSeeAccount", "t", "getNotSeeMine", "setNotSeeMine", "notSeeMine", "u", "getPersonalizeSetting", "setPersonalizeSetting", "personalizeSetting", BaseSwitches.V, "getSelfSetting", "setSelfSetting", "selfSetting", "w", "getInteractiveInfo", "setInteractiveInfo", "interactiveInfo", "x", "getLiveRoleGroup", "setLiveRoleGroup", "liveRoleGroup", "z", "getFinderTitle", "setFinderTitle", "finderTitle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getIdGroup", "setIdGroup", "idGroup", "B", "getProtectTitle", "setProtectTitle", "protectTitle", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderNewManagementUI extends MMFinderUI {

    /* renamed from: A, reason: from kotlin metadata */
    public View idGroup;

    /* renamed from: B, reason: from kotlin metadata */
    public View protectTitle;
    public boolean C;
    public Fragment D;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public View continueWatchSetting;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public View notSeeHim;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public View notSeeAccount;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public View notSeeMine;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public View personalizeSetting;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public View selfSetting;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public View interactiveInfo;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public View liveRoleGroup;

    /* renamed from: y, reason: collision with root package name */
    public boolean f103688y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public View finderTitle;

    public final void T6() {
        Object next;
        LinkedList linkedListB = ld2.g2.f297647a.b();
        int integer = k12.b.f285577e.u1().getInteger(4);
        View view = this.idGroup;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.ruj) : null;
        if (textView == null) {
            return;
        }
        Iterator it = linkedListB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((k91) next).getInteger(2) == integer) {
                    break;
                }
            }
        }
        k91 k91Var = (k91) next;
        textView.setText(k91Var != null ? k91Var.getString(0) : null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dtz;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.r7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.t7.class))});
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1010 && i17 == -1) {
            T6();
        }
        Fragment fragment = this.D;
        FinderNewSettingPrivacyPreference finderNewSettingPrivacyPreference = fragment instanceof FinderNewSettingPrivacyPreference ? (FinderNewSettingPrivacyPreference) fragment : null;
        if (finderNewSettingPrivacyPreference != null) {
            finderNewSettingPrivacyPreference.onActivityResult(i16, i17, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0316  */
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r37) {
        /*
            Method dump skipped, instructions count: 2624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderNewManagementUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (j42.r.g()) {
            View view = this.protectTitle;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.protectTitle;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setContinueWatchSetting(View view) {
        this.continueWatchSetting = view;
    }

    public final void setFinderTitle(View view) {
        this.finderTitle = view;
    }

    public final void setIdGroup(View view) {
        this.idGroup = view;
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

    public final void setProtectTitle(View view) {
        this.protectTitle = view;
    }

    public final void setSelfSetting(View view) {
        this.selfSetting = view;
    }
}
