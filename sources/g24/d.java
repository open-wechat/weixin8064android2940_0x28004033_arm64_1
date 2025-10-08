package g24;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f235245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f235246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f235247f;

    public d(String str, e eVar, c cVar) {
        this.f235245d = str;
        this.f235246e = eVar;
        this.f235247f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/adapter/GalleryAvatarAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.isSelected()) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", this.f235245d);
            intent.putExtra("Contact_ChatRoomId", this.f235246e.f235250e);
            intent.putExtra("CONTACT_INFO_UI_SOURCE", 15);
            oq4.l.j(this.f235247f.itemView.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/adapter/GalleryAvatarAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
