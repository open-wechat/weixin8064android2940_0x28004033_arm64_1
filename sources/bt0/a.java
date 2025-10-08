package bt0;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.test.TemplateTestUI;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TemplateTestUI f17749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TemplateTestUI templateTestUI) {
        super(0);
        this.f17749d = templateTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f17749d.findViewById(R.id.jsu);
    }
}
