package nb3;

import android.widget.ScrollView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f309638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.f309638d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (ScrollView) this.f309638d.findViewById(R.id.keyboard_change_scroll_view);
    }
}
