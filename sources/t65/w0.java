package t65;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class w0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f361913d;

    /* renamed from: e, reason: collision with root package name */
    public String f361914e;

    /* renamed from: f, reason: collision with root package name */
    public int f361915f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f361916g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f361917h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361913d = oh5.h.a(new s0(this));
        this.f361914e = "";
        this.f361916g = new ArrayList();
        this.f361917h = new ArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("KEY_CROP_IMAGE_PATH");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f361914e = stringExtra;
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("KEY_PERSON_IMAGE_LIST");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        this.f361917h = parcelableArrayListExtra;
        this.f361915f = parcelableArrayListExtra.size();
        v55.l0 l0Var = v55.l0.f378934a;
        ArrayList arrayList = this.f361917h;
        ArrayList arrayList2 = this.f361916g;
        l0Var.a(arrayList, arrayList2);
        arrayList2.add(0, new yo.d("TOP", new ArrayList()));
        ((MMComposeView) ((oh5.n) this.f361913d).getValue()).setContent(q1.i.c(1756060911, true, new v0(this)));
    }
}
