package gm;

import android.view.View;
import android.widget.AbsListView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.chatroom.ui.bc;
import com.tencent.mm.chatroom.ui.yb;

/* loaded from: classes12.dex */
public class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final bc f254296d;

    public c(View view, yb ybVar) {
        super(view);
        bc bcVar = (bc) view;
        this.f254296d = bcVar;
        bcVar.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        bcVar.setClickable(true);
        bcVar.setOnDayClickListener(ybVar);
    }
}
