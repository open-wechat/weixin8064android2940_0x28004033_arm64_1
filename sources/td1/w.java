package td1;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;

/* loaded from: classes7.dex */
public class w extends h3 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandDesktopView f363676d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppBrandDesktopView appBrandDesktopView, View view) {
        super(view);
        this.f363676d = appBrandDesktopView;
        v vVar = new v(this);
        TextView textView = (TextView) view.findViewById(R.id.wo);
        if (textView != null) {
            textView.setFocusable(false);
            textView.setOnClickListener(vVar);
            textView.setImportantForAccessibility(2);
            view.setImportantForAccessibility(1);
            view.setContentDescription(appBrandDesktopView.getContext().getString(R.string.l));
        }
        view.setOnClickListener(vVar);
    }
}
