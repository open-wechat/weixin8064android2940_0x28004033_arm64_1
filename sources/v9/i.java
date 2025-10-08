package v9;

import android.view.View;
import com.google.android.material.internal.NavigationMenuItemView;

/* loaded from: classes12.dex */
public class i extends g4.c {

    /* renamed from: e */
    public final /* synthetic */ NavigationMenuItemView f380308e;

    public i(NavigationMenuItemView navigationMenuItemView) {
        this.f380308e = navigationMenuItemView;
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.m(this.f380308e.D);
    }
}
