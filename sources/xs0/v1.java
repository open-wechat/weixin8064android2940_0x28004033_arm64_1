package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(b2 b2Var) {
        super(0);
        this.f427485d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427485d;
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        os0.l lVar = (os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class);
        u1 u1Var = new u1(b2Var);
        os0.v vVar = new os0.v((MaasSdkUIC) lVar);
        vVar.f322059f = u1Var;
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayListExtra = b2Var.getIntent().getParcelableArrayListExtra("Template_Media_List");
        if (parcelableArrayListExtra != null) {
            arrayList.addAll(parcelableArrayListExtra);
        }
        ArrayList arrayList2 = (ArrayList) vVar.f322054a;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", "setupMediaItemList: " + arrayList.size(), null);
        return vVar;
    }
}
