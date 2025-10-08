package p62;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.notice.BigGreenNoticeStatusView;

/* loaded from: classes3.dex */
public final class f9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324753d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (BigGreenNoticeStatusView) this.f324753d.findViewById(R.id.evp);
    }
}
