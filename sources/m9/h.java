package m9;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.List;
import t0.n;

/* loaded from: classes12.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final n f303600a = new n();

    public static h a(Context context, TypedArray typedArray, int i16) {
        int resourceId;
        if (!typedArray.hasValue(i16) || (resourceId = typedArray.getResourceId(i16, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static h b(Context context, int i16) throws Resources.NotFoundException {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i16);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return c(arrayList);
        } catch (Exception unused) {
            Integer.toHexString(i16);
            return null;
        }
    }

    public static h c(List list) {
        h hVar = new h();
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            Animator animator = (Animator) list.get(i16);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = a.f303589b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = a.f303590c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = a.f303591d;
            }
            i iVar = new i(startDelay, duration, interpolator);
            iVar.f303604d = objectAnimator.getRepeatCount();
            iVar.f303605e = objectAnimator.getRepeatMode();
            hVar.f303600a.put(propertyName, iVar);
        }
        return hVar;
    }

    public i d(String str) {
        n nVar = this.f303600a;
        if (nVar.getOrDefault(str, null) != null) {
            return (i) nVar.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return this.f303600a.equals(((h) obj).f303600a);
    }

    public int hashCode() {
        return this.f303600a.hashCode();
    }

    public String toString() {
        return "\n" + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f303600a + "}\n";
    }
}
