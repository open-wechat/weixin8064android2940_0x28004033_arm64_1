package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class w extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f147424d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f147425e;

    /* renamed from: f, reason: collision with root package name */
    public final int f147426f;

    /* renamed from: g, reason: collision with root package name */
    public final int f147427g;

    public w(Context context) {
        this.f147426f = is4.a.a(context, 0.5f);
        this.f147427g = is4.a.b(context, 16);
        Paint paint = new Paint();
        this.f147424d = paint;
        paint.setColor(context.getResources().getColor(R.color.BW_0_Alpha_0_1));
        Paint paint2 = new Paint();
        this.f147425e = paint2;
        paint2.setColor(context.getResources().getColor(R.color.BW_93));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        rect.bottom = this.f147426f;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        int childCount = recyclerView.getChildCount();
        int paddingLeft = recyclerView.getPaddingLeft();
        int i16 = this.f147427g + paddingLeft;
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = recyclerView.getChildAt(i17);
            float bottom = childAt.getBottom();
            float bottom2 = childAt.getBottom() + this.f147426f;
            if (i17 == childCount - 1) {
                canvas.drawRect(paddingLeft, bottom, width, bottom2, this.f147425e);
            } else {
                canvas.drawRect(i16, bottom, width, bottom2, this.f147424d);
            }
        }
    }
}
