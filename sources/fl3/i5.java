package fl3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSerializeClassDemoUI;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSerializeClassDemoUI f231389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f231390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f231391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(RepairerSerializeClassDemoUI repairerSerializeClassDemoUI, JSONObject jSONObject, String str) {
        super(0);
        this.f231389d = repairerSerializeClassDemoUI;
        this.f231390e = jSONObject;
        this.f231391f = str;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerSerializeClassDemoUI repairerSerializeClassDemoUI = this.f231389d;
        hl.f2 f2Var = (hl.f2) ((oh5.n) repairerSerializeClassDemoUI.e).getValue();
        if (f2Var.f262617b == null) {
            f2Var.f262617b = (TextView) f2Var.f262616a.findViewById(R.id.hpa);
        }
        f2Var.f262617b.setText("jsonTrim: \n" + this.f231390e);
        hl.f2 f2Var2 = (hl.f2) ((oh5.n) repairerSerializeClassDemoUI.e).getValue();
        if (f2Var2.f262618c == null) {
            f2Var2.f262618c = (TextView) f2Var2.f262616a.findViewById(R.id.psq);
        }
        f2Var2.f262618c.setText("xmlTrim: \n" + this.f231391f);
        return oh5.f0.f319900a;
    }
}
