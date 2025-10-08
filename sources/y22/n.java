package y22;

import ah0.v;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderTopicTabFragment;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderTopicTabParentFragment;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.activity.uic.i1;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.p5;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.b51;
import wq4.qa6;
import wq4.ur2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class n extends FinderActivityTabUIC {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public a22.a A4(qa6 tagInfo, boolean z16) {
        kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
        String string = tagInfo.getString(0);
        if (string == null) {
            string = "";
        }
        return new a22.a(-1, string, z16, tagInfo.getInteger(1), 1);
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public int D4() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l
    /* renamed from: E4 */
    public vr2 p4() {
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        y12.b bVarA = y12.a.a(y12.b.f428735e, 0L, null, stringExtra, 3, null);
        if (bVarA == null) {
            return null;
        }
        if (!bVarA.d()) {
            bVarA = null;
        }
        if (bVarA == null) {
            return null;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) bVarA.f282108b;
        b51 b51Var = fVar != null ? (b51) fVar.f66523d : null;
        if (b51Var != null) {
            return (vr2) b51Var.getCustom(1);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public boolean K4(vr2 topicInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        ur2 ur2Var = (ur2) topicInfo.getCustom(20);
        if (ur2Var == null) {
            return false;
        }
        a3();
        LinkedList list = ur2Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getList(...)");
        J4(list, false);
        return true;
    }

    @Override // b22.l
    /* renamed from: L4 */
    public void s4(vr2 vr2Var) {
        String string;
        Intent intent = getIntent();
        vr2 vr2Var2 = (vr2) this.f11280w;
        intent.putExtra("KEY_TOPIC_ID", vr2Var2 != null ? vr2Var2.getLong(1) : 0L);
        super.s4(vr2Var);
        long longExtra = getIntent().getLongExtra("key_ref_object_id", 0L);
        long longExtra2 = getIntent().getLongExtra("KEY_TOPIC_ID", 0L);
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        AppCompatActivity context = getActivity();
        vr2 vr2Var3 = (vr2) this.f11280w;
        if (vr2Var3 != null) {
            longExtra2 = vr2Var3.getLong(1);
        }
        vr2 vr2Var4 = (vr2) this.f11280w;
        if (vr2Var4 != null && (string = vr2Var4.getString(0)) != null) {
            stringExtra = string;
        }
        kotlin.jvm.internal.o.g(context, "context");
        gu guVar = (gu) z.f207384a.a(context).a(gu.class);
        guVar.C3("feedid", v.t(longExtra));
        guVar.C3("topicid", v.t(longExtra2));
        guVar.C3("topicname", stringExtra);
    }

    @Override // b22.p
    public void a3() {
        View viewFindViewById;
        if (o1() && (viewFindViewById = getActivity().findViewById(R.id.nvf)) != null) {
            viewFindViewById.setBackgroundResource(R.color.aaw);
        }
        setNormalStyle();
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l
    public boolean m4() {
        return this.f11279v != null;
    }

    @Override // b22.l
    public void t4(String tabName, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(tabName, "tabName");
        vr2 vr2Var = (vr2) this.f11280w;
        long j16 = vr2Var != null ? vr2Var.getLong(1) : 0L;
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("topicid", v.t(j16));
            jSONObject.put("topictag", stringExtra);
            jSONObject.put("tabtype", i16);
            p5 p5Var = p5.f230556a;
            AppCompatActivity context = getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
            p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "topictab", i17, jSONObject, false, 16, null);
        } catch (JSONException unused) {
        }
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC, b22.l
    public void v4() {
        String stringExtra = getIntent().getStringExtra("key_topic_title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        d05.e.launch$default(this, null, null, new m(this, getIntent().getIntExtra("key_topic_type", 1), stringExtra, getIntent().getLongExtra("key_feed_id", 0L), null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public FinderHomeTabFragment x4(qa6 tagInfo) {
        kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
        FinderTopicTabFragment finderTopicTabFragment = new FinderTopicTabFragment();
        finderTopicTabFragment.f121580p = tagInfo.getInteger(1) - 1;
        finderTopicTabFragment.f121581q = tagInfo.getString(0);
        finderTopicTabFragment.f96045u = tagInfo.getLong(2);
        String string = tagInfo.getString(0);
        if (string == null) {
            string = "";
        }
        finderTopicTabFragment.f96046v = string;
        return finderTopicTabFragment;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC
    public FinderActivityFragment z4(i1 mediaTabInfo, LinkedList tags) {
        kotlin.jvm.internal.o.g(mediaTabInfo, "mediaTabInfo");
        kotlin.jvm.internal.o.g(tags, "tags");
        FinderTopicTabParentFragment finderTopicTabParentFragment = new FinderTopicTabParentFragment();
        finderTopicTabParentFragment.f96319w = mediaTabInfo;
        finderTopicTabParentFragment.f96320x = tags;
        finderTopicTabParentFragment.f96321y = this.C;
        return finderTopicTabParentFragment;
    }
}
