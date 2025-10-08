package com.tencent.neattextview.textview.view;

import android.text.Layout;
import java.util.List;

/* loaded from: classes12.dex */
public class c implements rb5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NeatTextView f201822a;

    public c(NeatTextView neatTextView) {
        this.f201822a = neatTextView;
    }

    @Override // rb5.a
    public int a(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getLineTop(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.a(i16);
    }

    @Override // rb5.a
    public int b(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getLineStart(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.b(i16);
    }

    @Override // rb5.a
    public int c(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getLineBaseline(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.c(i16);
    }

    @Override // rb5.a
    public int d() {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getLineCount();
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.f344095j.size();
    }

    @Override // rb5.a
    public int e(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getLineBottom(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.e(i16);
    }

    @Override // rb5.a
    public float f(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1.0f;
            }
            return wrappedTxtLayout.getPrimaryHorizontal(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1.0f;
        }
        return cVar.f(i16);
    }

    @Override // rb5.a
    public int g(int i16, float f16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getOffsetForHorizontal(i16, f16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.g(i16, f16);
    }

    @Override // rb5.a
    public int h(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getLineForVertical(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.h(i16);
    }

    @Override // rb5.a
    public float i(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1.0f;
            }
            return wrappedTxtLayout.getLineRight(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1.0f;
        }
        return cVar.i(i16);
    }

    @Override // rb5.a
    public int j(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getEllipsisStart(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.j(i16);
    }

    @Override // rb5.a
    public int k(int i16, int i17) {
        NeatTextView neatTextView = this.f201822a;
        if (!neatTextView.f201801e) {
            rb5.c cVar = neatTextView.f201800d;
            if (cVar == null) {
                return -1;
            }
            return cVar.k(i16, i17);
        }
        int paddingLeft = i16 - neatTextView.getPaddingLeft();
        int paddingTop = i17 - neatTextView.getPaddingTop();
        Layout layout = neatTextView.getWrappedTextView().getLayout();
        if (layout == null) {
            return -1;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(paddingTop), paddingLeft);
        return ((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > paddingLeft ? layout.getOffsetToLeftOf(offsetForHorizontal) : offsetForHorizontal;
    }

    @Override // rb5.a
    public int l(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1;
            }
            return wrappedTxtLayout.getEllipsisCount(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1;
        }
        return cVar.l(i16);
    }

    @Override // rb5.a
    public List m() {
        rb5.c cVar;
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e || (cVar = neatTextView.f201800d) == null) {
            return null;
        }
        return cVar.m();
    }

    @Override // rb5.a
    public int n(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return 0;
            }
            return wrappedTxtLayout.getLineForOffset(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return 0;
        }
        return cVar.n(i16);
    }

    @Override // rb5.a
    public float o(int i16) {
        NeatTextView neatTextView = this.f201822a;
        if (neatTextView.f201801e) {
            Layout wrappedTxtLayout = neatTextView.getWrappedTxtLayout();
            if (wrappedTxtLayout == null) {
                return -1.0f;
            }
            return wrappedTxtLayout.getLineWidth(i16);
        }
        rb5.c cVar = neatTextView.f201800d;
        if (cVar == null) {
            return -1.0f;
        }
        return cVar.o(i16);
    }
}
