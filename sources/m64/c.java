package m64;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f302892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.f302892d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f302892d.getActivity();
        return new WeakReference(activity instanceof TextStatusEditActivity ? (TextStatusEditActivity) activity : null);
    }
}
