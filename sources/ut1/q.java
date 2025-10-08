package ut1;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public float f375600d;

    /* renamed from: e, reason: collision with root package name */
    public float f375601e;

    /* renamed from: f, reason: collision with root package name */
    public float f375602f;

    /* renamed from: g, reason: collision with root package name */
    public float f375603g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f375604h;

    /* renamed from: i, reason: collision with root package name */
    public float f375605i;

    /* renamed from: m, reason: collision with root package name */
    public float f375606m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorTextDecorationsContainer f375607n;

    public q(EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer) {
        this.f375607n = emojiEditorTextDecorationsContainer;
    }

    public final float a(MotionEvent motionEvent) {
        return (float) Math.toDegrees((float) Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0)));
    }

    public final float b(MotionEvent motionEvent) {
        return (float) Math.hypot(Math.abs(motionEvent.getX(1) - motionEvent.getX(0)), Math.abs(motionEvent.getY(1) - motionEvent.getY(0)));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$TextDecorationGesture", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(event, "event");
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = this.f375607n;
        if (!emojiEditorTextDecorationsContainer.isEnabled()) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$TextDecorationGesture", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextInputViewController.TextDecoration");
        t tVar = (t) tag;
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            Rect rect = tVar.f375621d;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (!emojiEditorTextDecorationsContainer.f92117i && !this.f375604h) {
                        float fAbs = Math.abs(event.getRawX() - this.f375600d);
                        float fAbs2 = Math.abs(event.getRawY() - this.f375601e);
                        int i16 = emojiEditorTextDecorationsContainer.f92116h;
                        if (fAbs > i16 || fAbs2 > i16) {
                            emojiEditorTextDecorationsContainer.f92117i = true;
                            WeImageView weImageView = emojiEditorTextDecorationsContainer.f92113e;
                            if (weImageView == null) {
                                kotlin.jvm.internal.o.o("removeTextIcon");
                                throw null;
                            }
                            weImageView.setImageResource(R.raw.icons_filled_delete);
                            TextView textView = emojiEditorTextDecorationsContainer.f92114f;
                            if (textView == null) {
                                kotlin.jvm.internal.o.o("removeTextLabel");
                                throw null;
                            }
                            textView.setText(R.string.bw7);
                            ViewGroup viewGroup = emojiEditorTextDecorationsContainer.f92112d;
                            if (viewGroup == null) {
                                kotlin.jvm.internal.o.o("removeTextArea");
                                throw null;
                            }
                            viewGroup.setActivated(false);
                            emojiEditorTextDecorationsContainer.b(view);
                            di5.a onTextDragStart = emojiEditorTextDecorationsContainer.getOnTextDragStart();
                            if (onTextDragStart != null) {
                                onTextDragStart.invoke();
                            }
                            m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "start dragging", null);
                        }
                    }
                    if (emojiEditorTextDecorationsContainer.f92117i) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.leftMargin += (int) (event.getRawX() - this.f375602f);
                        int rawY = layoutParams2.topMargin + ((int) (event.getRawY() - this.f375603g));
                        layoutParams2.topMargin = rawY;
                        rect.offsetTo(layoutParams2.leftMargin, rawY);
                        view.requestLayout();
                        boolean zContains = emojiEditorTextDecorationsContainer.f92119n.contains((int) event.getRawX(), (int) event.getRawY());
                        if (zContains != emojiEditorTextDecorationsContainer.f92118m) {
                            emojiEditorTextDecorationsContainer.f92118m = zContains;
                            if (zContains) {
                                WeImageView weImageView2 = emojiEditorTextDecorationsContainer.f92113e;
                                if (weImageView2 == null) {
                                    kotlin.jvm.internal.o.o("removeTextIcon");
                                    throw null;
                                }
                                weImageView2.setImageResource(R.raw.icons_filled_delete_on);
                                TextView textView2 = emojiEditorTextDecorationsContainer.f92114f;
                                if (textView2 == null) {
                                    kotlin.jvm.internal.o.o("removeTextLabel");
                                    throw null;
                                }
                                textView2.setText(R.string.bw8);
                                ViewGroup viewGroup2 = emojiEditorTextDecorationsContainer.f92112d;
                                if (viewGroup2 == null) {
                                    kotlin.jvm.internal.o.o("removeTextArea");
                                    throw null;
                                }
                                viewGroup2.setActivated(true);
                            } else {
                                WeImageView weImageView3 = emojiEditorTextDecorationsContainer.f92113e;
                                if (weImageView3 == null) {
                                    kotlin.jvm.internal.o.o("removeTextIcon");
                                    throw null;
                                }
                                weImageView3.setImageResource(R.raw.icons_filled_delete);
                                TextView textView3 = emojiEditorTextDecorationsContainer.f92114f;
                                if (textView3 == null) {
                                    kotlin.jvm.internal.o.o("removeTextLabel");
                                    throw null;
                                }
                                textView3.setText(R.string.bw7);
                                ViewGroup viewGroup3 = emojiEditorTextDecorationsContainer.f92112d;
                                if (viewGroup3 == null) {
                                    kotlin.jvm.internal.o.o("removeTextArea");
                                    throw null;
                                }
                                viewGroup3.setActivated(false);
                            }
                        }
                    } else if (this.f375604h && event.getPointerCount() >= 2) {
                        float fB = b(event);
                        float f16 = tVar.f375624g * (fB / this.f375605i);
                        tVar.f375624g = f16;
                        view.setScaleX(f16);
                        view.setScaleY(tVar.f375624g);
                        float fA = a(event);
                        float f17 = tVar.f375625h + (fA - this.f375606m);
                        tVar.f375625h = f17;
                        view.setRotation(f17);
                        this.f375605i = fB;
                        this.f375606m = fA;
                    }
                    this.f375602f = event.getRawX();
                    this.f375603g = event.getRawY();
                } else if (actionMasked == 5) {
                    emojiEditorTextDecorationsContainer.f92117i = false;
                    this.f375604h = true;
                    this.f375605i = b(event);
                    this.f375606m = a(event);
                    m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "ACTION_POINTER_DOWN", null);
                } else if (actionMasked == 6) {
                    m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "ACTION_POINTER_UP", null);
                }
            } else {
                if (this.f375604h) {
                    this.f375604h = false;
                    ie0.a.i(true, this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$TextDecorationGesture", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return true;
                }
                if (emojiEditorTextDecorationsContainer.f92117i) {
                    if (emojiEditorTextDecorationsContainer.f92118m) {
                        m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "remove text decoration: " + view.getTag(), null);
                        emojiEditorTextDecorationsContainer.removeView(view);
                        z16 = false;
                        emojiEditorTextDecorationsContainer.f92118m = false;
                    } else {
                        z16 = false;
                    }
                    emojiEditorTextDecorationsContainer.f92117i = z16;
                    di5.a onTextDragEnd = emojiEditorTextDecorationsContainer.getOnTextDragEnd();
                    if (onTextDragEnd != null) {
                        onTextDragEnd.invoke();
                    }
                    Rect rect2 = (Rect) emojiEditorTextDecorationsContainer.getGetRenderingBounds().invoke();
                    int iA = s65.x.a(emojiEditorTextDecorationsContainer.getContext(), 24.0f);
                    m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "drag stops at (" + view.getLeft() + ", " + view.getTop() + ", " + view.getRight() + ", " + view.getBottom() + "), bounds: " + rect2 + ", margin: " + iA, null);
                    if (view.getRight() - iA < rect2.left || view.getLeft() + iA > rect2.right || view.getTop() + iA > rect2.bottom || view.getBottom() - iA < rect2.top) {
                        Rect rect3 = (Rect) emojiEditorTextDecorationsContainer.getGetRenderingBounds().invoke();
                        int iWidth = (rect3.left + (rect3.width() / 2)) - (rect.width() / 2);
                        int iHeight = rect3.bottom - rect.height();
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                        int i17 = layoutParams4.leftMargin;
                        int i18 = layoutParams4.topMargin;
                        m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "animate text from (" + i17 + ", " + i18 + ") to (" + iWidth + ", " + iHeight + ')', null);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(300L);
                        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                        valueAnimatorOfFloat.addUpdateListener(new r(layoutParams4, i17, iWidth, i18, iHeight, tVar, view));
                        valueAnimatorOfFloat.start();
                    }
                } else if (kotlin.jvm.internal.o.b(view, emojiEditorTextDecorationsContainer.f92115g)) {
                    view.performClick();
                } else {
                    emojiEditorTextDecorationsContainer.b(view);
                }
                emojiEditorTextDecorationsContainer.invalidate();
            }
        } else {
            m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "ACTION_DOWN", null);
            this.f375600d = event.getRawX();
            this.f375602f = event.getRawX();
            this.f375601e = event.getRawY();
            this.f375603g = event.getRawY();
            emojiEditorTextDecorationsContainer.f92118m = false;
            emojiEditorTextDecorationsContainer.f92117i = false;
            ViewGroup viewGroup4 = emojiEditorTextDecorationsContainer.f92112d;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("removeTextArea");
                throw null;
            }
            viewGroup4.getGlobalVisibleRect(emojiEditorTextDecorationsContainer.f92119n);
            this.f375604h = false;
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$TextDecorationGesture", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
