package dg3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f211193d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity appCompatActivity) {
        super(0);
        this.f211193d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f211193d.findViewById(R.id.ccl);
    }
}
