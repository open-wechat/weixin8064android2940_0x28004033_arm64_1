package vi2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.s5;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public final class w extends s5 {

    /* renamed from: i */
    public final int f382426i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382426i = 20002;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public int B3() {
        return this.f382426i;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void D3() throws NoSuchAlgorithmException {
        int intExtra = getIntent().getIntExtra("key_finder_post_from", -1);
        if ((this.f127731f.length() == 0) && intExtra == 20) {
            super.D3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.s5
    public void F3() throws Resources.NotFoundException {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        PostMainUIC postMainUIC = (PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class);
        postMainUIC.b4();
        postMainUIC.T3();
    }
}
