package com.tencent.mm.plugin.repairer.ui.demo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import fl3.a1;
import fl3.c1;
import fl3.d1;
import fl3.s0;
import fl3.u0;
import fl3.w0;
import fl3.x0;
import fl3.y0;
import fl3.z0;
import hl.s1;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.n;
import wk5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/RepairerDemoSelectContactUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerDemoSelectContactUI extends BaseMvvmActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f148742f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f148743e = h.a(new d1(this));

    public final s1 L6() {
        return (s1) ((n) this.f148743e).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cfk;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || intent == null) {
            return;
        }
        if (i16 == 1 || i16 == 2) {
            m2.j("MicroMsg.RepairerChooseChatroomMemberUI", "selectUsernames " + intent.getStringExtra("Select_Conv_User"), null);
        }
        if (i16 == 3) {
            String stringExtra = intent.getStringExtra("select_chatrooms");
            if (stringExtra == null) {
                stringExtra = "";
            }
            List listB0 = n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
            if (!(!listB0.isEmpty())) {
                listB0 = null;
            }
            if (listB0 != null) {
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    m2.j("MicroMsg.RepairerChooseChatroomMemberUI", "selectUsername " + ((String) it.next()), null);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new s0(this));
        s1 s1VarL6 = L6();
        if (s1VarL6.f262921c == null) {
            s1VarL6.f262921c = (Button) s1VarL6.f262919a.findViewById(R.id.nge);
        }
        s1VarL6.f262921c.setOnClickListener(new u0(this));
        s1 s1VarL62 = L6();
        if (s1VarL62.f262925g == null) {
            s1VarL62.f262925g = (Button) s1VarL62.f262919a.findViewById(R.id.ngd);
        }
        s1VarL62.f262925g.setOnClickListener(new w0(this));
        s1 s1VarL63 = L6();
        if (s1VarL63.f262923e == null) {
            s1VarL63.f262923e = (Button) s1VarL63.f262919a.findViewById(R.id.ngu);
        }
        s1VarL63.f262923e.setOnClickListener(new x0(this));
        s1 s1VarL64 = L6();
        if (s1VarL64.f262922d == null) {
            s1VarL64.f262922d = (Button) s1VarL64.f262919a.findViewById(R.id.f43307nh1);
        }
        s1VarL64.f262922d.setOnClickListener(new y0(this));
        s1 s1VarL65 = L6();
        if (s1VarL65.f262920b == null) {
            s1VarL65.f262920b = (Button) s1VarL65.f262919a.findViewById(R.id.ngg);
        }
        s1VarL65.f262920b.setOnClickListener(new z0(this));
        s1 s1VarL66 = L6();
        if (s1VarL66.f262926h == null) {
            s1VarL66.f262926h = (Button) s1VarL66.f262919a.findViewById(R.id.ngs);
        }
        s1VarL66.f262926h.setOnClickListener(new a1(this));
        s1 s1VarL67 = L6();
        if (s1VarL67.f262924f == null) {
            s1VarL67.f262924f = (Button) s1VarL67.f262919a.findViewById(R.id.dbc);
        }
        s1VarL67.f262924f.setOnClickListener(new c1(this));
    }
}
