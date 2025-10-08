package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/chatroom/ui/ChatRoomBindAppUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "ui-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ChatRoomBindAppUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public r53.w2 f60759e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44504sb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_bind_param") : null;
        r53.w2 w2Var = serializableExtra instanceof r53.w2 ? (r53.w2) serializableExtra : null;
        this.f60759e = w2Var;
        if (w2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomBindAppUI", "openParam is null", null);
            finish();
            return;
        }
        setMMTitle("");
        setBackBtn(new a(this), R.raw.actionbar_icon_dark_close);
        View viewFindViewById = findViewById(R.id.f40184b00);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((Button) viewFindViewById).setOnClickListener(new d(this));
        View viewFindViewById2 = findViewById(R.id.ol6);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object[] objArr = new Object[1];
        r53.w2 w2Var2 = this.f60759e;
        String str = w2Var2 != null ? w2Var2.f342449h : null;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        textView.setText(context.getString(R.string.axz, objArr));
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        r53.w2 w2Var3 = this.f60759e;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(w2Var3 != null ? w2Var3.f342451m : null, true);
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatRoomBindAppUI", "contact is null", null);
            finish();
            return;
        }
        View viewFindViewById3 = findViewById(R.id.hke);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        r53.w2 w2Var4 = this.f60759e;
        ((com.tencent.mm.feature.avatar.w) zVar).aa(imageView, w2Var4 != null ? w2Var4.f342451m : null);
        View viewFindViewById4 = findViewById(R.id.on_);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context2 = getContext();
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String strH1 = d3VarN.h1();
        ((o53.a) u0Var).getClass();
        ((TextView) viewFindViewById4).setText(((w90.e) xVar).Ia(context2, nt0.x1.c(strH1), is4.a.h(getContext(), R.dimen.f36708ia)));
        View viewFindViewById5 = findViewById(R.id.ol7);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object[] objArr2 = new Object[1];
        r53.w2 w2Var5 = this.f60759e;
        String str2 = w2Var5 != null ? w2Var5.f342449h : null;
        objArr2[0] = str2 != null ? str2 : "";
        textView2.setText(context3.getString(R.string.f46800ay0, objArr2));
    }
}
