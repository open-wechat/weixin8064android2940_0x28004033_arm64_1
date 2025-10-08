package p62;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f325198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(AppCompatActivity appCompatActivity) {
        super(0);
        this.f325198d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f325198d.findViewById(R.id.backBtn);
    }
}
