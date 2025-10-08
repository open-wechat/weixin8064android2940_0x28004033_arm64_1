package com.tencent.mm.plugin.mmsight.segment;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.vlog.ui.thumb.EditFrameListView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackRecyclerView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a implements View.OnTouchListener {

    /* renamed from: d */
    public int f140166d = -1;

    /* renamed from: e */
    public int f140167e = -1;

    /* renamed from: f */
    public int f140168f;

    /* renamed from: g */
    public int f140169g;

    /* renamed from: h */
    public float f140170h;

    /* renamed from: i */
    public float f140171i;

    /* renamed from: m */
    public final /* synthetic */ EditSliderSeekBar f140172m;

    public a(EditSliderSeekBar editSliderSeekBar) {
        this.f140172m = editSliderSeekBar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        String str;
        int i16;
        int rightSliderBound;
        long leftSliderBound;
        long rightSliderBound2;
        boolean z16;
        a aVar = this;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        EditSliderSeekBar editSliderSeekBar = aVar.f140172m;
        int i17 = 0;
        if (!editSliderSeekBar.f140034e) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z17 = true;
        if (actionMasked != 0) {
            String str2 = "recyclerView";
            if (actionMasked != 1) {
                int i18 = 2;
                if (actionMasked == 2) {
                    if (!editSliderSeekBar.e(true) && !editSliderSeekBar.e(false)) {
                        ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return false;
                    }
                    editSliderSeekBar.getClass();
                    aVar.f140169g = 0;
                    boolean z18 = false;
                    while (aVar.f140169g < motionEvent.getPointerCount()) {
                        int pointerId = motionEvent.getPointerId(aVar.f140169g);
                        aVar.f140168f = pointerId;
                        int i19 = aVar.f140166d;
                        if (pointerId == i19 || pointerId == aVar.f140167e) {
                            boolean zF = editSliderSeekBar.f(pointerId == i19 ? z17 : i17, motionEvent.getX(aVar.f140169g));
                            if (editSliderSeekBar.f140038i && zF && !editSliderSeekBar.f140037h) {
                                editSliderSeekBar.performHapticFeedback(i17, i18);
                            }
                            editSliderSeekBar.f140037h = zF;
                            if (editSliderSeekBar.f140033d != null) {
                                int[] iArr = new int[i18];
                                editSliderSeekBar.getLocationOnScreen(iArr);
                                boolean z19 = aVar.f140168f == aVar.f140166d ? z17 : i17;
                                if (z19) {
                                    i16 = iArr[i17];
                                    rightSliderBound = editSliderSeekBar.getLeftSliderBound();
                                } else {
                                    i16 = iArr[i17];
                                    rightSliderBound = editSliderSeekBar.getRightSliderBound();
                                }
                                float f16 = i16 + rightSliderBound;
                                float f17 = f16 + editSliderSeekBar.f140051y;
                                cc4.e eVar = (cc4.e) editSliderSeekBar.f140033d;
                                cc4.c1 c1Var = eVar.f22855a;
                                cc4.f fVar = eVar.f22856b;
                                if (z19) {
                                    leftSliderBound = (long) ((fVar.f22861g.getLeftSliderBound() / fVar.f22860f.getFrameWidth()) * c1Var.f22831e);
                                    str = str2;
                                } else {
                                    str = str2;
                                    leftSliderBound = c1Var.f22830d + ((long) ((fVar.f22861g.getLeftSliderBound() / fVar.f22860f.getFrameWidth()) * (c1Var.d() - c1Var.f22830d)));
                                }
                                if (z19) {
                                    rightSliderBound2 = (long) ((fVar.f22861g.getRightSliderBound() / fVar.f22860f.getFrameWidth()) * c1Var.f22831e);
                                } else {
                                    rightSliderBound2 = c1Var.f22830d + ((long) ((fVar.f22861g.getRightSliderBound() / fVar.f22860f.getFrameWidth()) * (c1Var.d() - c1Var.f22830d)));
                                    leftSliderBound = leftSliderBound;
                                }
                                c1Var.f22830d = leftSliderBound;
                                c1Var.f22831e = rightSliderBound2;
                                cc4.h hVar = eVar.f22857c;
                                String str3 = hVar.f22865d;
                                fVar.f22861g.getLeftSliderBound();
                                fVar.f22861g.getRightSliderBound();
                                EditFrameListView editFrameListView = fVar.f22860f;
                                editFrameListView.getFrameWidth();
                                View view2 = fVar.itemView;
                                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                int validWidth = layoutParams.width - editFrameListView.getValidWidth();
                                layoutParams.width = editFrameListView.getValidWidth();
                                view2.setLayoutParams(layoutParams);
                                cc4.g gVar = hVar.f22868g;
                                if (gVar != null) {
                                    int adapterPosition = fVar.getAdapterPosition();
                                    MultiTrackCropView multiTrackCropView = ((cc4.f0) gVar).f22863a;
                                    cc4.c1 c1Var2 = multiTrackCropView.getTrackList().get(adapterPosition);
                                    kotlin.jvm.internal.o.f(c1Var2, "get(...)");
                                    cc4.c1 c1Var3 = c1Var2;
                                    com.tencent.mm.plugin.vlog.model.i1 i1Var = c1Var3.f22853n;
                                    if (z19) {
                                        float f18 = i1Var.f165556l.f296193h;
                                        cc4.c0 callback = multiTrackCropView.getCallback();
                                        if (callback != null) {
                                            callback.seekTo(c1Var3.f22836j + ((long) (c1Var3.f22830d / i1Var.f165556l.f296193h)));
                                        }
                                        MultiTrackRecyclerView multiTrackRecyclerView = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView.scrollBy(-validWidth, 0);
                                    } else {
                                        float f19 = i1Var.f165556l.f296193h;
                                        cc4.c0 callback2 = multiTrackCropView.getCallback();
                                        if (callback2 != null) {
                                            callback2.seekTo(c1Var3.f22836j + ((long) ((c1Var3.f22831e - c1Var3.f22830d) / i1Var.f165556l.f296193h)));
                                        }
                                    }
                                    cc4.c0 callback3 = multiTrackCropView.getCallback();
                                    if (callback3 != null) {
                                        callback3.c(adapterPosition - 1, z19, multiTrackCropView.getTrackList().get(adapterPosition).f22830d, multiTrackCropView.getTrackList().get(adapterPosition).f22831e);
                                    }
                                    int i26 = multiTrackCropView.f165984x;
                                    int i27 = multiTrackCropView.f165985y;
                                    float f26 = i26 - i27;
                                    if (f17 > f26) {
                                        MultiTrackRecyclerView multiTrackRecyclerView2 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView2 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                                        MultiTrackRecyclerView multiTrackRecyclerView3 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView3 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView2.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(multiTrackRecyclerView3.getHeight(), 1073741824));
                                        MultiTrackRecyclerView multiTrackRecyclerView4 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView4 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        int width = multiTrackRecyclerView4.getWidth();
                                        MultiTrackRecyclerView multiTrackRecyclerView5 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView5 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView4.layout(0, 0, width, multiTrackRecyclerView5.getHeight());
                                        MultiTrackRecyclerView multiTrackRecyclerView6 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView6 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView6.scrollBy((int) (f17 - f26), 0);
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    int i28 = multiTrackCropView.f165986z;
                                    if (f17 < i28 + i27) {
                                        MultiTrackRecyclerView multiTrackRecyclerView7 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView7 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                                        MultiTrackRecyclerView multiTrackRecyclerView8 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView8 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView7.measure(iMakeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(multiTrackRecyclerView8.getHeight(), 1073741824));
                                        MultiTrackRecyclerView multiTrackRecyclerView9 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView9 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        int width2 = multiTrackRecyclerView9.getWidth();
                                        MultiTrackRecyclerView multiTrackRecyclerView10 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView10 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView9.layout(0, 0, width2, multiTrackRecyclerView10.getHeight());
                                        MultiTrackRecyclerView multiTrackRecyclerView11 = multiTrackCropView.f165967d;
                                        if (multiTrackRecyclerView11 == null) {
                                            kotlin.jvm.internal.o.o(str);
                                            throw null;
                                        }
                                        multiTrackRecyclerView11.scrollBy((int) ((f17 - i28) - i27), 0);
                                        z16 = true;
                                    }
                                    if (z16) {
                                        Runnable runnable = multiTrackCropView.G;
                                        multiTrackCropView.removeCallbacks(runnable);
                                        multiTrackCropView.postDelayed(runnable, multiTrackCropView.F);
                                    }
                                }
                            } else {
                                str = str2;
                            }
                            z18 = true;
                            aVar = this;
                        } else {
                            str = str2;
                        }
                        aVar.f140169g++;
                        z17 = true;
                        str2 = str;
                        i18 = 2;
                        i17 = 0;
                    }
                    boolean z26 = z17;
                    if (z18) {
                        EditSliderSeekBar.b(editSliderSeekBar, z26);
                    }
                    ie0.a.i(z18, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return z18;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                            return false;
                        }
                    }
                }
            }
            int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
            aVar.f140168f = pointerId2;
            int i29 = aVar.f140166d;
            if (pointerId2 != i29 && pointerId2 != aVar.f140167e) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            b bVar = editSliderSeekBar.f140033d;
            if (bVar != null) {
                boolean z27 = pointerId2 == i29;
                cc4.e eVar2 = (cc4.e) bVar;
                cc4.c1 c1Var4 = eVar2.f22855a;
                c1Var4.f22839m = false;
                c1Var4.f22838l = false;
                cc4.f fVar2 = eVar2.f22856b;
                long leftSliderBound2 = z27 ? (long) ((fVar2.f22861g.getLeftSliderBound() / fVar2.f22860f.getFrameWidth()) * c1Var4.f22831e) : c1Var4.f22830d + ((long) ((fVar2.f22861g.getLeftSliderBound() / fVar2.f22860f.getFrameWidth()) * (c1Var4.d() - c1Var4.f22830d)));
                long rightSliderBound3 = z27 ? (long) ((fVar2.f22861g.getRightSliderBound() / fVar2.f22860f.getFrameWidth()) * c1Var4.f22831e) : c1Var4.f22830d + ((long) ((fVar2.f22861g.getRightSliderBound() / fVar2.f22860f.getFrameWidth()) * (c1Var4.d() - c1Var4.f22830d)));
                c1Var4.f22830d = leftSliderBound2;
                c1Var4.f22831e = rightSliderBound3;
                cc4.h hVar2 = eVar2.f22857c;
                String str4 = hVar2.f22865d;
                fVar2.f22860f.a(c1Var4, fVar2.f22858d, true, true);
                EditFrameListView editFrameListView2 = fVar2.f22860f;
                int showWidth = editFrameListView2.getShowWidth();
                int i36 = fVar2.f22859e;
                int minWidth = editFrameListView2.getMinWidth();
                EditSliderSeekBar editSliderSeekBar2 = fVar2.f22861g;
                editSliderSeekBar2.d(showWidth - (i36 * 2), minWidth, i36);
                ViewGroup.LayoutParams layoutParams2 = editSliderSeekBar2.getLayoutParams();
                layoutParams2.width = editFrameListView2.getValidWidth();
                editSliderSeekBar2.setLayoutParams(layoutParams2);
                View view3 = fVar2.itemView;
                ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                layoutParams3.width = editFrameListView2.getValidWidth();
                view3.setLayoutParams(layoutParams3);
                ViewGroup.LayoutParams layoutParams4 = editFrameListView2.getLayoutParams();
                layoutParams4.width = editFrameListView2.getValidWidth();
                editFrameListView2.setLayoutParams(layoutParams4);
                fVar2.itemView.setLayoutDirection(0);
                c1Var4.d();
                editFrameListView2.getTotalFrameWidth();
                cc4.g gVar2 = hVar2.f22868g;
                if (gVar2 != null) {
                    int adapterPosition2 = fVar2.getAdapterPosition();
                    MultiTrackCropView multiTrackCropView2 = ((cc4.f0) gVar2).f22863a;
                    multiTrackCropView2.f165983w = false;
                    multiTrackCropView2.c(false);
                    MultiTrackCropView.a(multiTrackCropView2);
                    multiTrackCropView2.f165978r = true;
                    MultiTrackRecyclerView multiTrackRecyclerView12 = multiTrackCropView2.f165967d;
                    if (multiTrackRecyclerView12 == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                    MultiTrackRecyclerView multiTrackRecyclerView13 = multiTrackCropView2.f165967d;
                    if (multiTrackRecyclerView13 == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    multiTrackRecyclerView12.measure(iMakeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(multiTrackRecyclerView13.getHeight(), 1073741824));
                    MultiTrackRecyclerView multiTrackRecyclerView14 = multiTrackCropView2.f165967d;
                    if (multiTrackRecyclerView14 == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    int width3 = multiTrackRecyclerView14.getWidth();
                    MultiTrackRecyclerView multiTrackRecyclerView15 = multiTrackCropView2.f165967d;
                    if (multiTrackRecyclerView15 == null) {
                        kotlin.jvm.internal.o.o("recyclerView");
                        throw null;
                    }
                    multiTrackRecyclerView14.layout(0, 0, width3, multiTrackRecyclerView15.getHeight());
                    int i37 = adapterPosition2 - 1;
                    long j16 = multiTrackCropView2.getTrackList().get(adapterPosition2).f22830d;
                    long j17 = multiTrackCropView2.getTrackList().get(adapterPosition2).f22831e;
                    cc4.c0 callback4 = multiTrackCropView2.getCallback();
                    if (callback4 != null) {
                        callback4.a(i37, z27, multiTrackCropView2.getTrackList().get(adapterPosition2).f22830d, multiTrackCropView2.getTrackList().get(adapterPosition2).f22831e);
                    }
                    multiTrackCropView2.removeCallbacks(multiTrackCropView2.G);
                }
            }
            EditSliderSeekBar.c(editSliderSeekBar, aVar.f140168f == aVar.f140166d, false);
            if (aVar.f140168f == aVar.f140166d) {
                aVar.f140166d = -1;
            } else {
                aVar.f140167e = -1;
            }
            editSliderSeekBar.f140037h = false;
            EditSliderSeekBar.b(editSliderSeekBar, false);
            ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        int actionIndex = motionEvent.getActionIndex();
        aVar.f140169g = actionIndex;
        aVar.f140168f = motionEvent.getPointerId(actionIndex);
        aVar.f140170h = motionEvent.getX(aVar.f140169g);
        float y16 = motionEvent.getY(aVar.f140169g);
        aVar.f140171i = y16;
        if (EditSliderSeekBar.a(editSliderSeekBar, editSliderSeekBar.f140039m, aVar.f140170h, y16)) {
            if (editSliderSeekBar.e(true)) {
                ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            b bVar2 = editSliderSeekBar.f140033d;
            if (bVar2 != null) {
                ((cc4.e) bVar2).a(true);
            }
            aVar.f140166d = aVar.f140168f;
            int i38 = editSliderSeekBar.f140039m.getBounds().left;
            editSliderSeekBar.getClass();
            EditSliderSeekBar.c(editSliderSeekBar, true, true);
            EditSliderSeekBar.b(editSliderSeekBar, true);
            ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (!EditSliderSeekBar.a(editSliderSeekBar, editSliderSeekBar.f140040n, aVar.f140170h, aVar.f140171i)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (editSliderSeekBar.e(false)) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        b bVar3 = editSliderSeekBar.f140033d;
        if (bVar3 != null) {
            ((cc4.e) bVar3).a(false);
        }
        aVar.f140167e = aVar.f140168f;
        int i39 = editSliderSeekBar.f140040n.getBounds().right;
        editSliderSeekBar.getClass();
        EditSliderSeekBar.c(editSliderSeekBar, false, true);
        EditSliderSeekBar.b(editSliderSeekBar, true);
        ie0.a.i(true, this, "com/tencent/mm/plugin/mmsight/segment/EditSliderSeekBar$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
