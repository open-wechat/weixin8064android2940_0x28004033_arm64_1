package kj3;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorFrameView;
import com.tencent.mm.plugin.recordvideo.ui.editor.item.EditorItemContainer;

/* loaded from: classes10.dex */
public final class i implements f {

    /* renamed from: a */
    public final /* synthetic */ EditorItemContainer f290636a;

    public i(EditorItemContainer editorItemContainer) {
        this.f290636a = editorItemContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kj3.f
    public void a(View itemView, MotionEvent event) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(event, "event");
        EditorItemContainer editorItemContainer = this.f290636a;
        if (editorItemContainer.f146880J) {
            editorItemContainer.g();
            int actionMasked = event.getActionMasked();
            Runnable runnable = editorItemContainer.A;
            if (actionMasked == 0) {
                editorItemContainer.removeCallbacks(runnable);
                if ((itemView instanceof z) || (itemView instanceof c0)) {
                    editorItemContainer.i(itemView, false);
                    return;
                } else {
                    editorItemContainer.i(itemView, true);
                    return;
                }
            }
            ViewGroup viewGroup = editorItemContainer.f146885q;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    boolean z16 = itemView instanceof c0;
                    if (!(z16 || (itemView instanceof z) || editorItemContainer.H != 0) && (itemView instanceof jk3.s)) {
                        float[] contentBoundary = ((jk3.s) itemView).getContentBoundary();
                        float f16 = contentBoundary[0];
                        float f17 = contentBoundary[1];
                        float f18 = contentBoundary[2];
                        float f19 = contentBoundary[3];
                        Rect rect = xh3.n.f423882c;
                        boolean z17 = f16 <= ((float) rect.left);
                        EditorFrameView editorFrameView = editorItemContainer.f146886r;
                        if (editorFrameView != null) {
                            editorFrameView.setVisibility(z17 ? 0 : 4);
                        }
                        boolean z18 = f17 <= ((float) rect.top);
                        EditorFrameView editorFrameView2 = editorItemContainer.f146887s;
                        if (editorFrameView2 != null) {
                            editorFrameView2.setVisibility(z18 ? 0 : 4);
                        }
                        boolean z19 = f18 >= ((float) rect.right);
                        EditorFrameView editorFrameView3 = editorItemContainer.f146888t;
                        if (editorFrameView3 != null) {
                            editorFrameView3.setVisibility(z19 ? 0 : 4);
                        }
                        boolean z26 = f19 >= ((float) rect.bottom);
                        EditorFrameView editorFrameView4 = editorItemContainer.f146889u;
                        if (editorFrameView4 != null) {
                            editorFrameView4.setVisibility(z26 ? 0 : 4);
                        }
                    }
                    if (z16 || (itemView instanceof z)) {
                        return;
                    }
                    int pointerCount = event.getPointerCount();
                    float y16 = 0.0f;
                    float x16 = 0.0f;
                    for (int i16 = 0; i16 < pointerCount; i16++) {
                        y16 += event.getY(i16);
                        x16 += event.getX(i16);
                    }
                    float f26 = pointerCount;
                    float f27 = x16 / f26;
                    if (viewGroup.getTop() > 0 && y16 / f26 > ((float) viewGroup.getTop()) && ((float) viewGroup.getLeft()) < f27 && ((float) viewGroup.getRight()) > f27) {
                        editorItemContainer.b(true);
                        if (editorItemContainer.f146891w == null) {
                            editorItemContainer.f146891w = itemView;
                            itemView.animate().alpha(0.5f).setDuration(100L).start();
                        }
                    } else {
                        editorItemContainer.b(false);
                        if (editorItemContainer.f146891w != null) {
                            editorItemContainer.f146891w = null;
                            itemView.animate().alpha(1.0f).setDuration(100L).start();
                        }
                    }
                    viewGroup.setVisibility(0);
                    di5.l lVar = editorItemContainer.deleteStateListener;
                    if (lVar != null) {
                        lVar.invoke(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    return;
                }
            }
            boolean z27 = itemView instanceof l;
            boolean z28 = itemView instanceof b0;
            boolean z29 = itemView instanceof z;
            if (editorItemContainer.f146891w != null) {
                editorItemContainer.post(new h(editorItemContainer, itemView));
            } else if (editorItemContainer.f146894z != null) {
                editorItemContainer.postDelayed(runnable, 1500L);
            }
            viewGroup.setVisibility(8);
            di5.l lVar2 = editorItemContainer.deleteStateListener;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
            EditorFrameView editorFrameView5 = editorItemContainer.f146886r;
            if (editorFrameView5 != null) {
                editorFrameView5.setVisibility(4);
            }
            EditorFrameView editorFrameView6 = editorItemContainer.f146887s;
            if (editorFrameView6 != null) {
                editorFrameView6.setVisibility(4);
            }
            EditorFrameView editorFrameView7 = editorItemContainer.f146888t;
            if (editorFrameView7 != null) {
                editorFrameView7.setVisibility(4);
            }
            EditorFrameView editorFrameView8 = editorItemContainer.f146889u;
            if (editorFrameView8 == null) {
                return;
            }
            editorFrameView8.setVisibility(4);
        }
    }
}
