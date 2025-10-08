package r85;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import b45.f0;
import b45.g0;
import bv4.n0;
import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewFragment;
import com.tencent.mm.feature.forward.ui.ForwardMsgPreviewUI;
import com.tencent.mm.sdk.platformtools.x8;
import d05.j0;
import di5.l;
import ds2.d0;
import e45.i1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import x25.a0;
import x25.l0;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ boolean f343400d;

    /* renamed from: e */
    public final /* synthetic */ d f343401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, d dVar) {
        super(1);
        this.f343400d = z16;
        this.f343401e = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intentPutStringArrayListExtra;
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null) {
            List namelist = a0Var.f419579b;
            boolean z16 = this.f343400d;
            d dVar = this.f343401e;
            if (z16) {
                AppCompatActivity activity = dVar.getActivity();
                Intent intent = dVar.getActivity().getIntent();
                if (intent != null) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.addAll(namelist);
                    intentPutStringArrayListExtra = intent.putStringArrayListExtra("Select_Contact", arrayList);
                } else {
                    intentPutStringArrayListExtra = null;
                }
                activity.setResult(-1, intentPutStringArrayListExtra);
                dVar.getActivity().finish();
            } else {
                d0 d0Var = (d0) n0.c(d0.class);
                AppCompatActivity activity2 = dVar.getActivity();
                b bVar = new b(dVar);
                ((g0) d0Var).getClass();
                o.g(namelist, "namelist");
                o.g(activity2, "activity");
                Intent intentPutExtra = new Intent().putExtra("Select_Conv_User", x8.c1(namelist, ","));
                o.f(intentPutExtra, "putExtra(...)");
                j0.a(intentPutExtra, i1.class);
                j15.c cVar = new j15.c();
                cVar.d(intentPutExtra);
                j15.d dVar2 = cVar.f276078a;
                dVar2.f276079a = activity2;
                cVar.b(ForwardMsgPreviewFragment.class);
                cVar.c(false);
                dVar2.f276082d.y(1);
                cVar.a(ForwardMsgPreviewUI.class.getName());
                cVar.h(new f0(bVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
