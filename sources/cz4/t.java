package cz4;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.activity.ImageQueryPersonUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar) {
        super(1);
        this.f207236d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        yo.a it = (yo.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z zVar = this.f207236d;
        AppCompatActivity activity = zVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((k2) d05.z.f207384a.a(activity).a(k2.class)).B3();
        AppCompatActivity activity2 = zVar.getActivity();
        Intent intent = new Intent(zVar.getContext(), (Class<?>) ImageQueryPersonUI.class);
        intent.putExtra("KEY_CROP_IMAGE_PATH", it.f437930b);
        z65.n0 n0VarD3 = zVar.D3();
        n0VarD3.getClass();
        String labelId = it.f437929a;
        kotlin.jvm.internal.o.g(labelId, "labelId");
        intent.putParcelableArrayListExtra("KEY_PERSON_IMAGE_LIST", (ArrayList) ((LinkedHashMap) n0VarD3.f442196u).get(labelId));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageUIC$showImageResultComposeView$1$1", "invoke", "(Lcom/tencent/mm/data/CropImageItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity2, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageUIC$showImageResultComposeView$1$1", "invoke", "(Lcom/tencent/mm/data/CropImageItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
