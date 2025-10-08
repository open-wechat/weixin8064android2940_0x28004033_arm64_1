package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/fav/ui/FavChangeTagUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/fav/ui/n0", "ui-fav_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FavChangeTagUI extends MMActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final n0 f94757f = new n0(null);

    /* renamed from: e, reason: collision with root package name */
    public EditText f94758e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aav;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(is4.a.r(getContext(), R.string.c9g));
        View viewFindViewById = findViewById(R.id.dhu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f94758e = (EditText) viewFindViewById;
        String stringExtra = getIntent().getStringExtra("origin_name");
        EditText editText = this.f94758e;
        if (editText == null) {
            kotlin.jvm.internal.o.o("coreEditText");
            throw null;
        }
        editText.setText(stringExtra);
        EditText editText2 = this.f94758e;
        if (editText2 == null) {
            kotlin.jvm.internal.o.o("coreEditText");
            throw null;
        }
        editText2.requestFocus();
        EditText editText3 = this.f94758e;
        if (editText3 == null) {
            kotlin.jvm.internal.o.o("coreEditText");
            throw null;
        }
        editText3.addTextChangedListener(new o0());
        addTextOptionMenu(0, getString(R.string.f46412v5), new p0(this, stringExtra), null, com.tencent.mm.ui.xa.GREEN);
        setBackBtn(new q0(this));
    }
}
