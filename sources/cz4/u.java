package cz4;

import android.content.Intent;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.view.activity.ImageQueryGalleryUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207244d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar) {
        super(1);
        this.f207244d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l lVar;
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z zVar = this.f207244d;
        ArrayList arrayList = (ArrayList) zVar.D3().f442187i.getValue();
        kotlin.jvm.internal.o.d(arrayList);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            yo.d dVar = (yo.d) it5.next();
            ArrayList arrayList3 = dVar.f437953b;
            if (!(arrayList3 == null || arrayList3.isEmpty())) {
                arrayList2.addAll(dVar.f437953b);
            }
        }
        AppCompatActivity activity = zVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((k2) d05.z.f207384a.a(activity).a(k2.class)).B3();
        bz4.a.d(bz4.a.f18829a, 1, 0, 0, 6, null);
        Iterator<? extends Parcelable> it6 = arrayList2.iterator();
        int i16 = 0;
        while (true) {
            if (!it6.hasNext()) {
                lVar = new oh5.l(-1, 0L);
                break;
            }
            Parcelable next = it6.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            QueryImageData queryImageData = (QueryImageData) next;
            if (kotlin.jvm.internal.o.b(queryImageData.f50557f, it)) {
                lVar = new oh5.l(Integer.valueOf(i16), Long.valueOf(queryImageData.f50555d));
                break;
            }
            i16 = i17;
        }
        int iIntValue = ((Number) lVar.f319907d).intValue();
        ((Number) lVar.f319908e).longValue();
        if (iIntValue != -1) {
            AppCompatActivity activity2 = zVar.getActivity();
            Intent intent = new Intent(zVar.getContext(), (Class<?>) ImageQueryGalleryUI.class);
            intent.putExtra("KEY_IMAGE_CURRENT_INDEX", iIntValue);
            intent.putParcelableArrayListExtra("KEY_IMAGE_DATA", arrayList2);
            if (((y65.d) zVar.D3().f442183e.getValue()) == y65.d.f432521f || zVar.D3().N3(it)) {
                intent.putExtra("KEY_IMAGE_KEY_WORDS", zVar.f207293g);
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent);
            Collections.reverse(arrayList4);
            ie0.a.d(activity2, arrayList4.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageUIC$showImageResultComposeView$1$2", "invoke", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList4.get(0));
            ie0.a.f(activity2, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageUIC$showImageResultComposeView$1$2", "invoke", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
