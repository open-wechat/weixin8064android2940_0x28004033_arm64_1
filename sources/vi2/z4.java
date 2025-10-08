package vi2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import fk2.p5;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class z4 extends UIComponent implements b32.k1 {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f382459d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f382460e;

    /* renamed from: f, reason: collision with root package name */
    public int f382461f;

    /* renamed from: g, reason: collision with root package name */
    public di5.p f382462g;

    /* renamed from: h, reason: collision with root package name */
    public List f382463h;

    /* renamed from: i, reason: collision with root package name */
    public t4 f382464i;

    /* renamed from: m, reason: collision with root package name */
    public int f382465m;

    /* renamed from: n, reason: collision with root package name */
    public String f382466n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382465m = -1;
        this.f382466n = "";
    }

    public final void B3(int i16, String str, int i17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (i16 == 0) {
                jSONObject.put("topic_num", this.f382461f);
            } else {
                jSONObject.put("topic", str);
                jSONObject.put("num", i17);
            }
        } catch (JSONException unused) {
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        p5.e(p5.f230556a, jzVar != null ? jzVar.J3() : null, "post_comm_topic_page", i16, jSONObject, false, 16, null);
    }

    public final void C3() {
        ma5.g gVarJ = new g32.h2(1, np2.c.e(getActivity())).j();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) activity);
        gVarJ.K(new y4(this));
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        this.f382460e = false;
        C3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        C3();
    }
}
