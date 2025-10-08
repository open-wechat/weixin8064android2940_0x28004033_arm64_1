package com.tencent.mm.plugin.finder.member.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.i8;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import dz0.w6;
import ff2.b;
import fk2.q2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mf2.a;
import mf2.c;
import org.json.JSONException;
import p55.d;
import ph5.o1;
import wq4.kr2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberBanUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes2.dex */
public final class FinderMemberBanUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b2o;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return o1.a(b.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(a3.a(R.color.aaw));
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        int intExtra = getIntent().getIntExtra("key_finder_member_status", 0);
        int intExtra2 = getIntent().getIntExtra("key_finder_member_visitor_status", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("key_self_flag", false);
        m2.j("Finder.FinderMemberBanUI", "create %s, status %d", stringExtra, Integer.valueOf(intExtra));
        if (stringExtra == null || intExtra != 2) {
            finish();
            return;
        }
        if (intExtra2 == 0) {
            ((TextView) findViewById(R.id.o_w)).setText(getString(R.string.elm));
            Button button = (Button) findViewById(R.id.b2z);
            button.setText(getString(R.string.f46425vi));
            button.setOnClickListener(new c(this));
            ((TextView) findViewById(R.id.a3a)).setVisibility(8);
        } else if (intExtra2 != 2) {
            ((TextView) findViewById(R.id.o_w)).setText(getString(R.string.elm));
            Button button2 = (Button) findViewById(R.id.b2z);
            button2.setText(getString(R.string.f46425vi));
            button2.setOnClickListener(new mf2.b(this));
            ((TextView) findViewById(R.id.a3a)).setVisibility(8);
        } else {
            String string = getContext().getString(R.string.eln, getContext().getString(R.string.elo), getContext().getString(R.string.elp));
            o.f(string, "getString(...)");
            ArrayList arrayList = new ArrayList();
            String str = String.format("https://" + w9.a(R.string.fyt) + "/cgi-bin/readtemplate?lang=%s&t=weixin_agreement&s=video", Arrays.copyOf(new Object[]{k2.f(getContext())}, 1));
            o.f(str, "format(...)");
            arrayList.add(str);
            String str2 = String.format("https://" + w9.a(R.string.fyt) + "/cgi-bin/readtemplate?lang=%s&t=weixin_agreement&s=video_guide", Arrays.copyOf(new Object[]{k2.f(getContext())}, 1));
            o.f(str2, "format(...)");
            arrayList.add(str2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(getContext().getString(R.string.elo));
            arrayList2.add(getContext().getString(R.string.elp));
            i8 i8Var = i8.f96776a;
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            View viewFindViewById = findViewById(R.id.o_w);
            o.f(viewFindViewById, "findViewById(...)");
            i8.f(i8Var, context, (TextView) viewFindViewById, "Finder.FinderMemberBanUI", string, arrayList, arrayList2, null, 64, null);
            Button button3 = (Button) findViewById(R.id.b2z);
            button3.setText(getString(R.string.f46425vi));
            button3.setOnClickListener(new a(this));
            if (booleanExtra) {
                kr2 kr2VarG0 = ((w6) n0.c(w6.class)).ke().G0("AuthorProfileMemberShipZone");
                ra raVarI0 = ((w6) n0.c(w6.class)).ke().I0("AuthorProfileMemberShipZone");
                if (kr2VarG0 != null && raVarI0 != null) {
                    q2.f230565a.e("3", raVarI0, kr2VarG0, 2, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
                }
            }
            ((w6) n0.c(w6.class)).ke().Q("AuthorProfileMemberShipZone");
            ((w6) n0.c(w6.class)).ke().R0("FinderMyTab", new int[]{32});
            ((w6) n0.c(w6.class)).ke().R0("ProfileEntrance", new int[]{32});
        }
        setBackBtn(new mf2.d(this), R.raw.actionbar_icon_dark_close);
    }
}
