package fd;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class n extends AppCompatTextView {

    /* renamed from: g */
    public final List f227840g;

    /* renamed from: h */
    public final StringBuilder f227841h;

    /* renamed from: i */
    public r f227842i;

    /* renamed from: m */
    public final e4 f227843m;

    public n(Context context) {
        super(context, null);
        this.f227840g = new ArrayList(4);
        this.f227841h = new StringBuilder(100);
        this.f227842i = null;
        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new m(this), true);
        this.f227843m = e4Var;
        setTextSize(12.0f);
        setTextColor(-65536);
        setFocusable(false);
        setClickable(false);
        setOnClickListener(null);
        e4Var.c(1000L, 1000L);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
