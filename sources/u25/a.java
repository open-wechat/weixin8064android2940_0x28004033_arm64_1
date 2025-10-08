package u25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.ChatRoomPreviewHalfScreen;
import d05.j0;
import d35.l2;
import d35.w2;
import java.util.ArrayList;
import java.util.List;
import s25.j;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f369195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f369196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f369197f;

    public a(b bVar, s0 s0Var, j jVar) {
        this.f369195d = bVar;
        this.f369196e = s0Var;
        this.f369197f = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/item/extension/addressbook/LabelListItemExtension$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f369196e.f20431e;
        j jVar = this.f369197f;
        String str = jVar.f351530f;
        String string = jVar.f351531g.toString();
        this.f369195d.getClass();
        m2.j("MicroMsg.LabelListItemExtension", "goToPreviewLabel() called with: context = " + context + ", labelId = " + str, null);
        List listJ = ((kz2.b) lz2.a.a()).j(str);
        if (!x8.L0(listJ)) {
            Intent intent = new Intent();
            intent.putExtra("titile", string);
            j0.a(intent, d35.b.class);
            j0.a(intent, z25.c.class);
            j0.a(intent, w2.class);
            j0.a(intent, l2.class);
            intent.putExtra("KEY_NEED_SEAR_HEADER", false);
            intent.putExtra("custom_contact", x8.c1(listJ, ","));
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = context;
            cVar.d(intent);
            cVar.e(true);
            cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
            cVar.b(ChatRoomPreviewHalfScreen.class);
            cVar.f();
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/item/extension/addressbook/LabelListItemExtension$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
