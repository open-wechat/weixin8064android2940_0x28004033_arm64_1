package v9;

import android.view.View;
import com.google.android.material.internal.NavigationMenuItemView;

/* loaded from: classes12.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f380309d;

    public j(u uVar) {
        this.f380309d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
        u uVar = this.f380309d;
        l lVar = uVar.f380322h;
        if (lVar != null) {
            lVar.f380312f = true;
        }
        l0.u itemData = navigationMenuItemView.getItemData();
        boolean zQ = uVar.f380320f.q(itemData, uVar, 0);
        if (itemData != null && itemData.isCheckable() && zQ) {
            uVar.f380322h.w(itemData);
        }
        l lVar2 = uVar.f380322h;
        if (lVar2 != null) {
            lVar2.f380312f = false;
        }
        uVar.e(false);
    }
}
